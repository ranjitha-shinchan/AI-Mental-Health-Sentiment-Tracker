"""Optional authenticated guidance endpoint. Requires a configured Gemini model and HTTPS deployment."""
import os
import requests
import firebase_admin
from firebase_admin import auth
from flask import Flask,request,jsonify
app=Flask(__name__);app.config['MAX_CONTENT_LENGTH']=4096
firebase_admin.initialize_app()
MOODS={'Happy','Sad','Excited','Neutral','Uncertain'}
@app.post('/guidance')
def guidance():
    bearer=request.headers.get('Authorization','')
    if not bearer.startswith('Bearer '): return jsonify(error='Unauthorized'),401
    try: auth.verify_id_token(bearer[7:],check_revoked=True)
    except Exception: return jsonify(error='Unauthorized'),401
    body=request.get_json(silent=True)
    if not isinstance(body,dict) or set(body)!={'mood'} or not isinstance(body['mood'],str) or body['mood'] not in MOODS: return jsonify(error='Invalid mood'),400
    key=os.environ.get('GEMINI_API_KEY');model=os.environ.get('GEMINI_MODEL')
    if not key or not model: return jsonify(error='Service not configured'),503
    prompt=('Write one brief optional general wellness suggestion for a user who selected '+body['mood']+'. Do not diagnose, infer risk, provide medical advice, recommend medication, or claim to know the user. Encourage appropriate human support when needed. Return plain text only, maximum 60 words.')
    try:
        response=requests.post(f'https://generativelanguage.googleapis.com/v1beta/models/{model}:generateContent',headers={'x-goog-api-key':key},json={'contents':[{'parts':[{'text':prompt}]}],'generationConfig':{'maxOutputTokens':160}},timeout=12)
        response.raise_for_status();parts=response.json()['candidates'][0]['content']['parts'];text=' '.join(p['text'] for p in parts if isinstance(p.get('text'),str)).strip()
        if not text: raise ValueError('No guidance')
        return jsonify(suggestion=text[:1000])
    except (requests.RequestException,KeyError,IndexError,ValueError,TypeError): return jsonify(error='Guidance unavailable'),502

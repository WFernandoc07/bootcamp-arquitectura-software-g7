from flask import Flask
import redis
import os

app = Flask(__name__)

# Conectar a Redis usando el nombre del servicio
cache = redis.Redis(host='redis', port=6379, decode_responses=True)

def get_hit_count():
    retries = 5
    while True:
        try:
            return cache.incr('hits')
        except redis.exceptions.ConnectionError as exc:
            if retries == 0:
                raise exc
            retries -= 1

@app.route('/')
def hello():
    count = get_hit_count()
    html = f"""
    <html>
    <head>
        <title>Contador Docker</title>
        <style>
            body {{ 
                font-family: Arial; 
                text-align: center; 
                padding: 50px;
                background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
                color: white;
            }}
            .container {{ 
                background: rgba(255,255,255,0.1); 
                padding: 40px; 
                border-radius: 20px;
                backdrop-filter: blur(10px);
            }}
            .count {{ 
                font-size: 72px; 
                font-weight: bold; 
                margin: 20px 0;
                text-shadow: 2px 2px 4px rgba(0,0,0,0.3);
            }}
        </style>
    </head>
    <body>
        <div class="container">
            <h1>🐳 Contador de Visitas Docker</h1>
            <p>Esta página ha sido visitada:</p>
            <div class="count">{count}</div>
            <p>veces</p>
            <hr style="border-color: rgba(255,255,255,0.3);">
            <p>Backend: Python + Flask | Cache: Redis</p>
        </div>
    </body>
    </html>
    """
    return html

if __name__ == "__main__":
    app.run(host='0.0.0.0', port=5000, debug=True)
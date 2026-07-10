# pip install 로 설치한 FastAPI import
from fastapi import FastAPI

app = FastAPI()

# GET("/")
@app.get("/")
def health_check():
    return {
        "status" : "OK",
        "code" : 200,
        "message" : "FastAPI Server HI!"
    }


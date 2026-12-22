from fastapi import FastAPI
from config import settings 
# settings라는 변수에 인스턴스 선언해놨으니 클래스명 대신 변수 

app = FastAPI(title=settings.app_name)

@app.get("/config")
def config():
    return {
        "app_name" : settings.app_name,
        "model_name" : settings.model_name,
        "api_key" : settings.api_key
    }
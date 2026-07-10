import os # 하드웨어에 저장되어 있는 파일을 읽어올 수 있게 함 -> env 등의 파일들
from dotenv import load_dotenv

# .env 를 읽어올 수 있는 객체 생성 
load_dotenv()

class Settings:
    app_name = os.getenv("APP_NAME")
    api_key = os.getenv("API_KEY")
    model_name = os.getenv("MODEL_NAME")

settings = Settings()


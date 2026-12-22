from fastapi import FastAPI
from app.api.chat_router import router as chat_router
# from app.api.rag_router import router as rag_router
# as 별칭을 정해서 router라고 똑같은 변수명이 겹치는 문제를 해결


# Swagger 설정 
app = FastAPI(
    title = "FastAPI Router Server",
    description="Spring Backend와 소통하는 AI Server",
    version="1.0.0"
)

@app.get("/")
def health_check():
    return {"status" : "ok", "code" : 200, "message" : "server good"}


# 라우터 등록 
app.include_router(chat_router)

# main.py 는 이렇게 FastAPI 객체 만들고 라우터 등록하는 게 역할 끝 !
# 개별 api는 파일별로
# 그리고 라우터를 등록해서 그렇게 다른 파일에 있는 api를 가져옴
# => 자바의 빈등록이랑 유사 
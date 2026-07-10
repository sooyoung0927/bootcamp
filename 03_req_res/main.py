# FastAPI 에서 req,res를 명확하게 정의 
# Pydantic Schema를 활용해서 spring에서의 dto+valid를 적용

from fastapi import FastAPI
from pydantic import BaseModel, Field
# BaseModel 은 DTO 역할을 하는 객체
# Field 는 Validation 역할 

app = FastAPI()

# /chat 이라는 요청이 오면 requestBody에 {"question" : "질문"} 으로 담겨서 오게 할거임
# {"question" : "질문"} 을 하나의 클래스 객체 like DTO 처럼 만들 것이다 
# Pydantic 객체로 만들 때 클래스 생성 시 BaseModel 을 넣어준다 

# Pydantic은 타입 검증을 자동으로 수행하게 된다
# 만약 타입 힌트를 int로 두었는데 정수로 변환될 수 없는 "안녕"과 같은 값이 넘어오게 된다면 자동으로 오류를 냄
# 추가적으로 Field를 활용하게 되면 더 구체적인 조건을 지정할 수 있다

# 요청 객체 = RequestDTO
class ChatRequest(BaseModel):
    # ge : greater equals = 크거나 같은 = 이상
    # le : less equals = 작거나 같은 = 이하 
    # -> el 표기법 
    question : str = Field(min_length=1,max_length=20, description="사용자 질문") # 필드 및 타입 선언 

# 응답 객체 = ResponseDTO
class ChatResponse(BaseModel):
    question : str
    answer : str
    model : str
    used_token : int 
    

# 요청과 응답의 타입을 우리가 만든 클래스로 선언함
# 응답 시 활용할 클래스는 엔트포인트 두번째 인자에 작성 
@app.post("/chat", response_model=ChatResponse)
def chatbot(request : ChatRequest) :
        
    return ChatResponse(
        question = request.question,
        answer = f"{request.question}에 대한 답변",
        model = "gemini-flash",
        used_token = 10000
    )
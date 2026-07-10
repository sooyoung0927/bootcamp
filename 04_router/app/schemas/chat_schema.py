from pydantic import BaseModel, Field


# 요청 객체 = RequestDTO
class ChatRequest(BaseModel):
    question : str = Field(min_length=1,max_length=20, description="사용자 질문") 
# 응답 객체 = ResponseDTO
class ChatResponse(BaseModel):
    question : str
    answer : str
    model : str
    used_token : int 
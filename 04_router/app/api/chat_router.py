from fastapi import APIRouter
from app.schemas.chat_schema import ChatRequest,ChatResponse

router = APIRouter(
    # @RequestMapping 
    prefix="/api/vi/chat",
    tags=["Chat-API"]
)


# /api/v1/chat POST 요청을 처리하는 함수
# 첫번쨰 인자는 경로, 두번쨰는 응답 타입 
@router.post("", response_model=ChatResponse)
def chat(request : ChatRequest) :
    return ChatResponse(
        question=request.question,
        answer=f"{request.question}에 대한 답변",
        model="gemini flash",
        used_token=10000
    )


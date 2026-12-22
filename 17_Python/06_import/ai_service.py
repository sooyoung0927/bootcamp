# 외부 AI를 끌어다와서 굴리고 답변을 리턴하는 서비스클래스로서 역할
# 생성자에는 어떤 ai모델을 쓸지

class AIService:
    
    # 기본 생성자  및 변수 초기화 
    def __init__(self):
        self.model_name = "tts-ai-model"
        
    def answer(self, question : str) -> dict : 
        
        # 딕셔너리 = 자바의 맵 
        return {
            "model" : self.model_name,
            "question" : question,
            "answer" : f"{question}에 대한 AI 응답"
        }
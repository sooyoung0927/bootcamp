from fastapi import FastAPI

app = FastAPI()

# 여러 자료형을 반환하는 API
# QueryStringPatameter : /hello?num1=2&num2
# PathVariable : /hello/1
# RequestBody 

# step01. 쿼리 파라미터 전달 받기 
# 쿼리 파라미터 : url 뒤에 ?key-value 형태로 전달되는 값을 의미
# 매개변수부에 받을 변수명 작성 
# /hello-query?name="sooy"
@app.get("/hello-query")
def hello_query(name : str):
    return {
        "message" : f"Hello! {name}!"
    }
    
    
# step02. PathVariable 전달받기
# /course/1
# /course/{courseId}
@app.get("/courses/{course_id}")
def find_by_course_id(course_id : int) :
    return{
        "course_id" : course_id,
        "title" : f"{course_id}번 강의 제목"
    }
    
    
# step03. 여러 값을 전달할 땐 post, requestBody 활용
@app.post("/chat")
def chatbot(request : dict) :
    # 딕셔너리에 있는 특정 값 꺼내는 방법
    # request["key"]
    question = request["question"]
    
    return{
        "question" : f"당신의 질문 : {question}",
        "answer" : f"{question}에 대한 대답"
    }
    
    
# 지금 post 요청의 형태는 requestDTO,responseDTO가 없기 때문에 유지보수성이 좋지 않다 
# Pydantic Schema
# java에서의 req, res 객체라고 생각하면 된다 
# 자동 Valid 기능이 추가되어있다 
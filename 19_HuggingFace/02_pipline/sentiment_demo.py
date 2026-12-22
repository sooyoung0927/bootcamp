# torch는 딥러닝 모델의 학습 및 추론을 지원하는 라이브러리
# CPU / GPU 를 추론 시 활용한 용도로 사용
# 1. 의존성 주입
import torch
from transformers import pipeline
from typing import Any

# 2. ai 모델 가져오기 
# 해당 모델은 huggingface에 있는 영어 문장 긍정/부정 분류 ai 모델
MODEL_ID = "distilbert/distilbert-base-uncased-finetuned-sst-2-english"

# 3. 파이프라인 만들기
def create_sentiment_analyzer()-> Any :
    
    # CPU / GPU
    # torch.cuda.is_available() GPU 사용 가능 여부를 확인해서 
    # 0은 첫 번째 GPU, -1은 GPU가 아닌 CPU를 활용함 
    device = 0 if torch.cuda.is_available() else -1
    
    # pipline()은 토큰화 -> 모델 추론 -> 결과 반환 과정을 한꺼번에 처리한다
    # 최초 실행 시 모델과 tokenizer를 내려받게 된다
    return pipeline(
        
        # 수행할 작업을 저장 => huggingface의 task
        task = "sentiment-analysis",
        
        # 위에 선언한 모델을 지정
        model = MODEL_ID,
        
        # 모델을 실행할 CPU or GPU를 지정
        device = device
    )
    
    
# 4. 문장과 감정 분석 결과를 보기 좋게 출력
# sentence : 사용자 입력 문장 / prediction : 입력 문장에 대한 값
def print_prediction(sentence : str, prediction : dict[str,Any]) -> None:
    
    #  감성 분석 모델 응답 결과 양식 -> {"label" : "POSITIVE", "store" : 0.9998}
    label = str(prediction["label"])
    score = float(prediction["score"])
    
    print(f"사용자 입력 문장 : {sentence}")
    print(f"사용자 감정 상태 : {label}")
    print(f"감정 정확도 점수 : {score:.4f}")
    # .4f : 실수를 소수점 아래 4자리까지 출력하도록
    print("-"*50)
    
    
# 5. 단일 문장 감정 분석 함수 -> 실제로 ai를 입힐 문장을 넣어 동작하도록 함 : 이게 실세 서비스에서는 사용자가 입력한 값이 돼야 함
def analyze_single_sentence(analyzer : Any) -> None :
    sentence = "i am soooo sleepy"
    
    # 문장이 하나여도 pipeline 결과를 List로 반환하기 위해 [0]으로 한다 
    prediction = analyzer(sentence)[0]
    
    print("\n[단일 문장 감정 분석 동작...]")
    print_prediction(sentence, prediction)
    
    
#  복수 문장 감정 분석 
def analyze_multi_sentences(analyzer : Any) -> None :
    sentences= [
        "This library is simple and useful.",
        "The service was slow and disappointing.",
        "I am happy to learn how AI models work.",
        "I expected a better result.",
    ]
    
    predictions = analyzer(sentences)
    
    print("\n[여러 문장 분석 동작...]")
    
    # zip() 은 사용자 입력 문장과 예측 결과를 1개의 쌍으로 묶는다
    # 1회 반복 시 1번 입력 문장 <-> 1번 결과 이렇게 묶인다
    for sentence , prediction in zip(sentences,predictions):
        print_prediction(sentence,prediction)
    
    

    

# 실제로 전체가 실행될 수 있도록 묶음
def main()->None:
    print("HuggingFace 감정 분석 실습")
    print(f"사용하는 Model : {MODEL_ID}")
    
    try:
        #  파이프라인을 리턴 -> 모델을 사용할 준비를 해줌
        analyzer = create_sentiment_analyzer() 
        
        # 단일 문장 감정 분석 실습 함수 호출
        # analyze_single_sentence(analyzer)
        analyze_multi_sentences(analyzer)

        
    except Exception as e:
        print("\n 모델 실행 중 오류 발생 !!")
        print(f"오류 내용 : {e}")
        
# 메인 실행
main()

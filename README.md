# Calculator in the Cloud 🧮☁️

Java Socket API를 활용한 네트워크 기반 계산기 애플리케이션

## 📌 프로젝트 정보
- **과목**: Computer Networking
- **과제**: Program Assignment #1
- **학생**: 조민영 (CHo, Minyoung)
- **마감**: 2025.11.10

## 🎯 주요 기능
- 4가지 사칙연산 지원 (ADD, SUB, MUL, DIV)
- ThreadPool을 이용한 다중 클라이언트 동시 처리 (최대 10개)
- HTTP 기반 프로토콜 설계
- 포괄적인 예외 처리
- 설정 파일 기반 서버 정보 관리

## 🏗️ 시스템 구조
```
[Client]                    [Server]
   ↓                           ↓
CalculatorClient         CalculatorServer
ConfigReader      ←→     ThreadPool (10)
                            ↓
                       ClientHandler
                            ↓
                        Calculator
```

## 📡 프로토콜
**요청**: `COMMAND operand1 operand2`  
**응답**: `STATUS_CODE|RESULT|ERROR_TYPE`

### 명령어
- ADD: 덧셈
- SUB: 뺄셈  
- MUL: 곱셈
- DIV: 나눗셈

### 상태 코드
- 200: 성공
- 400: 에러

## 🚀 실행 방법

### 서버 실행
```bash
cd src
javac server/*.java protocol/*.java
java server.CalculatorServer
```

### 클라이언트 실행
```bash
cd src
javac client/*.java protocol/*.java
java client.CalculatorClient
```

## 📁 프로젝트 구조
```
Calculator_Project/
├── src/
│   ├── protocol/
│   │   └── Protocol.java
│   ├── server/
│   │   ├── CalculatorServer.java
│   │   ├── ClientHandler.java
│   │   └── Calculator.java
│   └── client/
│       ├── CalculatorClient.java
│       └── ConfigReader.java
└── README.md
```

## 📖 상세 문서
자세한 내용은 [Wiki](../../wiki)를 참고하세요.

## 🔧 기술 스택
- Java Socket API
- ThreadPool (ExecutorService)
- BufferedReader/PrintWriter
- ASCII 텍스트 프로토콜

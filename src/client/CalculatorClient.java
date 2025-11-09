package client;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;
import protocol.Protocol;

/**
 * Calculator 클라이언트 메인 클래스
 * 사용자 입력을 받아서 서버에 전송하고 결과를 출력합니다.
 */
public class CalculatorClient {
    private String serverAddress;
    private int serverPort;
    
    public CalculatorClient(String serverAddress, int serverPort) {
        this.serverAddress = serverAddress;
        this.serverPort = serverPort;
    }
    
    /**
     * 서버에 연결하여 계산 요청을 보내고 결과를 받습니다.
     * 
     * @param request 계산 요청 문자열 (예: "ADD 10 20")
     */
    public void sendRequest(String request) {
        try (
            Socket socket = new Socket(serverAddress, serverPort);
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream()))
        ) {
            System.out.println("\n서버에 연결됨: " + serverAddress + ":" + serverPort);
            
            // 요청 전송
            System.out.println("요청 전송: " + request);
            out.println(request);
            
            // 응답 받기
            String response = in.readLine();
            System.out.println("서버 응답: " + response);
            
            // 응답 파싱 및 출력
            parseAndDisplayResponse(request, response);
            
        } catch (IOException e) {
            System.err.println("서버 연결 실패: " + e.getMessage());
            System.err.println("서버가 실행 중인지 확인하세요.");
        }
    }
    
    /**
     * 서버 응답을 파싱하여 사용자 친화적으로 출력
     * 
     * @param request 원래 요청
     * @param response 서버 응답 (예: "200|30|" 또는 "400||DIVIDE_BY_ZERO")
     */
    private void parseAndDisplayResponse(String request, String response) {
        if (response == null) {
            System.out.println("[결과] 서버 응답 없음");
            return;
        }
        
        String[] parts = response.split("\\" + Protocol.DELIMITER);
        
        if (parts.length < 2) {
            System.out.println("[결과] 잘못된 응답 형식");
            return;
        }
        
        String statusCode = parts[0];
        
        if (statusCode.equals(Protocol.STATUS_OK)) {
            // 성공
            String result = parts[1];
            System.out.println("========================================");
            System.out.println("[결과] 성공!");
            System.out.println("계산식: " + request);
            System.out.println("답: " + result);
            System.out.println("========================================");
            
        } else if (statusCode.equals(Protocol.STATUS_ERROR)) {
            // 에러
            String errorType = parts.length > 2 ? parts[2] : "UNKNOWN_ERROR";
            System.out.println("========================================");
            System.out.println("[결과] 오류 발생!");
            System.out.println("요청: " + request);
            System.out.println("오류 타입: " + errorType);
            System.out.println("오류 설명: " + getErrorDescription(errorType));
            System.out.println("========================================");
        }
    }
    
    /**
     * 에러 타입에 대한 설명 반환
     */
    private String getErrorDescription(String errorType) {
        switch (errorType) {
            case Protocol.ERR_DIVIDE_BY_ZERO:
                return "0으로 나눌 수 없습니다.";
            case Protocol.ERR_TOO_MANY_ARGS:
                return "인자가 너무 많습니다. (2개만 필요)";
            case Protocol.ERR_TOO_FEW_ARGS:
                return "인자가 부족합니다. (2개 필요)";
            case Protocol.ERR_INVALID_COMMAND:
                return "알 수 없는 명령어입니다. (ADD, SUB, MUL, DIV만 가능)";
            case Protocol.ERR_INVALID_NUMBER:
                return "숫자 형식이 잘못되었습니다.";
            default:
                return "알 수 없는 오류";
        }
    }
    
    /**
     * 클라이언트 메인 실행
     */
    public static void main(String[] args) {
        // 설정 파일에서 서버 정보 로드
        ConfigReader config = new ConfigReader();
        CalculatorClient client = new CalculatorClient(
            config.getServerAddress(), 
            config.getServerPort()
        );
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("===========================================");
        System.out.println("     Calculator Client");
        System.out.println("===========================================");
        System.out.println("사용법: COMMAND operand1 operand2");
        System.out.println("명령어: ADD, SUB, MUL, DIV");
        System.out.println("예시: ADD 10 20");
        System.out.println("종료: exit 입력");
        System.out.println("===========================================\n");
        
        // 무한 루프로 사용자 입력 받기
        while (true) {
            System.out.print("계산식 입력> ");
            String input = scanner.nextLine().trim();
            
            if (input.equalsIgnoreCase("exit")) {
                System.out.println("클라이언트를 종료합니다.");
                break;
            }
            
            if (input.isEmpty()) {
                continue;
            }
            
            // 서버에 요청 전송
            client.sendRequest(input);
        }
        
        scanner.close();
    }
}
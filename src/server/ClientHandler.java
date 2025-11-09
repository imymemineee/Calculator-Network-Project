package server;

import java.io.*;
import java.net.Socket;
import protocol.Protocol;

/**
 * 각 클라이언트의 요청을 처리하는 핸들러 (Runnable)
 * ThreadPool에서 실행되어 클라이언트와 통신합니다.
 */
public class ClientHandler implements Runnable {
    private Socket clientSocket;
    private Calculator calculator;
    
    public ClientHandler(Socket socket) {
        this.clientSocket = socket;
        this.calculator = new Calculator();
    }
    
    @Override
    public void run() {
        try (
            BufferedReader in = new BufferedReader(
                new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter out = new PrintWriter(
                clientSocket.getOutputStream(), true)
        ) {
            System.out.println("클라이언트 연결됨: " + clientSocket.getInetAddress());
            
            // 클라이언트로부터 요청 받기
            String request = in.readLine();
            System.out.println("받은 요청: " + request);
            
            // 요청 처리 및 응답 생성
            String response = processRequest(request);
            
            // 응답 전송
            out.println(response);
            System.out.println("응답 전송: " + response);
            
        } catch (IOException e) {
            System.err.println("클라이언트 처리 중 오류: " + e.getMessage());
        } finally {
            try {
                clientSocket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    
    /**
     * 클라이언트 요청을 파싱하고 계산 수행
     * 
     * @param request 클라이언트 요청 (예: "ADD 10 20")
     * @return 프로토콜 형식의 응답 (예: "200|30|")
     */
    private String processRequest(String request) {
        if (request == null || request.trim().isEmpty()) {
            return Protocol.STATUS_ERROR + Protocol.DELIMITER 
                   + Protocol.DELIMITER + "EMPTY_REQUEST";
        }
        
        // 요청 파싱: "ADD 10 20" -> ["ADD", "10", "20"]
        String[] tokens = request.trim().split("\\s+");
        
        // 명령어 검증
        if (tokens.length < 1) {
            return Protocol.STATUS_ERROR + Protocol.DELIMITER 
                   + Protocol.DELIMITER + Protocol.ERR_INVALID_COMMAND;
        }
        
        String command = tokens[0].toUpperCase();
        
        // 인자 개수 검증
        if (tokens.length < 3) {
            return Protocol.STATUS_ERROR + Protocol.DELIMITER 
                   + Protocol.DELIMITER + Protocol.ERR_TOO_FEW_ARGS;
        }
        
        if (tokens.length > 3) {
            return Protocol.STATUS_ERROR + Protocol.DELIMITER 
                   + Protocol.DELIMITER + Protocol.ERR_TOO_MANY_ARGS;
        }
        
        // 숫자 파싱
        try {
            double operand1 = Double.parseDouble(tokens[1]);
            double operand2 = Double.parseDouble(tokens[2]);
            
            // 계산 수행
            Calculator.Result result = calculator.calculate(command, operand1, operand2);
            
            // 프로토콜 형식으로 반환
            return result.toProtocolMessage();
            
        } catch (NumberFormatException e) {
            return Protocol.STATUS_ERROR + Protocol.DELIMITER 
                   + Protocol.DELIMITER + Protocol.ERR_INVALID_NUMBER;
        }
    }
}
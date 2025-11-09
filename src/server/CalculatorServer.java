package server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import protocol.Protocol;

/**
 * Calculator 서버 메인 클래스
 * ThreadPool을 사용하여 여러 클라이언트를 동시에 처리합니다.
 */
public class CalculatorServer {
    private static final int THREAD_POOL_SIZE = 10;  // 최대 동시 처리 클라이언트 수
    private int port;
    private ExecutorService threadPool;
    
    public CalculatorServer(int port) {
        this.port = port;
        this.threadPool = Executors.newFixedThreadPool(THREAD_POOL_SIZE);
    }
    
    /**
     * 서버 시작
     */
    public void start() {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("===========================================");
            System.out.println("Calculator Server 시작!");
            System.out.println("포트: " + port);
            System.out.println("ThreadPool 크기: " + THREAD_POOL_SIZE);
            System.out.println("클라이언트 연결 대기 중...");
            System.out.println("===========================================");
            
            // 무한 루프로 클라이언트 연결 대기
            while (true) {
                try {
                    // 클라이언트 연결 수락
                    Socket clientSocket = serverSocket.accept();
                    
                    // ThreadPool에 작업 할당
                    threadPool.execute(new ClientHandler(clientSocket));
                    
                } catch (IOException e) {
                    System.err.println("클라이언트 연결 수락 중 오류: " + e.getMessage());
                }
            }
            
        } catch (IOException e) {
            System.err.println("서버 소켓 생성 실패: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // 서버 종료시 ThreadPool 정리
            threadPool.shutdown();
        }
    }
    
    /**
     * 서버 메인 실행
     */
    public static void main(String[] args) {
        int port = Protocol.DEFAULT_PORT;  // 기본 포트 1234
        
        // 커맨드 라인 인자로 포트 지정 가능
        if (args.length > 0) {
            try {
                port = Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {
                System.err.println("잘못된 포트 번호. 기본 포트 사용: " + Protocol.DEFAULT_PORT);
            }
        }
        
        // 서버 생성 및 시작
        CalculatorServer server = new CalculatorServer(port);
        server.start();
    }
}
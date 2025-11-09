package client;

import java.io.*;
import protocol.Protocol;

/**
 * server_info.dat 파일에서 서버 정보를 읽는 클래스
 * 파일이 없으면 기본값(localhost, 1234)을 사용합니다.
 */
public class ConfigReader {
    private String serverAddress;
    private int serverPort;
    
    /**
     * 설정 파일을 읽어서 서버 정보 로드
     */
    public ConfigReader() {
        loadConfig();
    }
    
    /**
     * server_info.dat 파일 읽기
     * 파일 형식:
     *   서버주소
     *   포트번호
     * 
     * 예시:
     *   localhost
     *   1234
     */
    private void loadConfig() {
        File configFile = new File(Protocol.CONFIG_FILE);
        
        // 파일이 없으면 기본값 사용
        if (!configFile.exists()) {
            System.out.println("[INFO] 설정 파일이 없습니다. 기본값 사용:");
            System.out.println("  서버: " + Protocol.DEFAULT_SERVER);
            System.out.println("  포트: " + Protocol.DEFAULT_PORT);
            
            this.serverAddress = Protocol.DEFAULT_SERVER;
            this.serverPort = Protocol.DEFAULT_PORT;
            return;
        }
        
        // 파일 읽기
        try (BufferedReader reader = new BufferedReader(new FileReader(configFile))) {
            String addressLine = reader.readLine();
            String portLine = reader.readLine();
            
            if (addressLine != null && portLine != null) {
                this.serverAddress = addressLine.trim();
                this.serverPort = Integer.parseInt(portLine.trim());
                
                System.out.println("[INFO] 설정 파일에서 서버 정보 로드:");
                System.out.println("  서버: " + serverAddress);
                System.out.println("  포트: " + serverPort);
            } else {
                throw new IOException("설정 파일 형식 오류");
            }
            
        } catch (IOException | NumberFormatException e) {
            System.err.println("[ERROR] 설정 파일 읽기 실패. 기본값 사용:");
            System.err.println("  서버: " + Protocol.DEFAULT_SERVER);
            System.err.println("  포트: " + Protocol.DEFAULT_PORT);
            System.err.println("  오류: " + e.getMessage());
            
            this.serverAddress = Protocol.DEFAULT_SERVER;
            this.serverPort = Protocol.DEFAULT_PORT;
        }
    }
    
    public String getServerAddress() {
        return serverAddress;
    }
    
    public int getServerPort() {
        return serverPort;
    }
}
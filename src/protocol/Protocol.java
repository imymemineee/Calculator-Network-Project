package protocol;

/**
 * Calculator 애플리케이션의 통신 프로토콜 상수 정의
 * 클라이언트-서버 간 메시지 형식과 코드를 정의합니다.
 */
public class Protocol {
    
    // ========== 명령어 (Commands) ==========
    public static final String CMD_ADD = "ADD";  // 덧셈
    public static final String CMD_SUB = "SUB";  // 뺄셈
    public static final String CMD_MUL = "MUL";  // 곱셈
    public static final String CMD_DIV = "DIV";  // 나눗셈
    
    // ========== 상태 코드 (Status Codes) ==========
    public static final String STATUS_OK = "200";      // 성공
    public static final String STATUS_ERROR = "400";   // 클라이언트 에러
    
    // ========== 에러 타입 (Error Types) ==========
    public static final String ERR_DIVIDE_BY_ZERO = "DIVIDE_BY_ZERO";      // 0으로 나누기
    public static final String ERR_TOO_MANY_ARGS = "TOO_MANY_ARGS";        // 인자 개수 초과
    public static final String ERR_TOO_FEW_ARGS = "TOO_FEW_ARGS";          // 인자 개수 부족
    public static final String ERR_INVALID_COMMAND = "INVALID_COMMAND";    // 잘못된 명령어
    public static final String ERR_INVALID_NUMBER = "INVALID_NUMBER";      // 숫자 형식 오류
    
    // ========== 구분자 (Delimiter) ==========
    public static final String DELIMITER = "|";  // 응답 메시지의 필드 구분자
    
    // ========== 기본 설정 (Default Configuration) ==========
    public static final String DEFAULT_SERVER = "localhost";
    public static final int DEFAULT_PORT = 1234;
    public static final String CONFIG_FILE = "server_info.dat";
}
package server;

import protocol.Protocol;

/**
 * 실제 계산을 수행하는 클래스
 * 4가지 기본 연산(+, -, *, /)을 지원하고 예외 처리를 담당합니다.
 */
public class Calculator {
    
    /**
     * 연산을 수행하고 결과를 반환합니다.
     * 
     * @param command 명령어 (ADD, SUB, MUL, DIV)
     * @param operand1 첫 번째 피연산자
     * @param operand2 두 번째 피연산자
     * @return 계산 결과를 담은 Result 객체
     */
    public Result calculate(String command, double operand1, double operand2) {
        try {
            double result = 0;
            
            switch (command) {
                case Protocol.CMD_ADD:
                    result = operand1 + operand2;
                    break;
                    
                case Protocol.CMD_SUB:
                    result = operand1 - operand2;
                    break;
                    
                case Protocol.CMD_MUL:
                    result = operand1 * operand2;
                    break;
                    
                case Protocol.CMD_DIV:
                    // 0으로 나누기 체크
                    if (operand2 == 0) {
                        return new Result(false, 0, Protocol.ERR_DIVIDE_BY_ZERO);
                    }
                    result = operand1 / operand2;
                    break;
                    
                default:
                    return new Result(false, 0, Protocol.ERR_INVALID_COMMAND);
            }
            
            // 성공
            return new Result(true, result, null);
            
        } catch (Exception e) {
            return new Result(false, 0, "CALCULATION_ERROR");
        }
    }
    
    /**
     * 계산 결과를 담는 내부 클래스
     */
    public static class Result {
        private boolean success;      // 성공 여부
        private double value;          // 계산 결과값
        private String errorType;      // 에러 타입 (성공시 null)
        
        public Result(boolean success, double value, String errorType) {
            this.success = success;
            this.value = value;
            this.errorType = errorType;
        }
        
        public boolean isSuccess() {
            return success;
        }
        
        public double getValue() {
            return value;
        }
        
        public String getErrorType() {
            return errorType;
        }
        
        /**
         * 프로토콜 형식으로 응답 메시지 생성
         * 형식: STATUS_CODE|RESULT|ERROR_TYPE
         */
        public String toProtocolMessage() {
            if (success) {
                // 성공: 200|결과값|
                return Protocol.STATUS_OK + Protocol.DELIMITER 
                       + value + Protocol.DELIMITER;
            } else {
                // 실패: 400||에러타입
                return Protocol.STATUS_ERROR + Protocol.DELIMITER 
                       + Protocol.DELIMITER + errorType;
            }
        }
    }
}
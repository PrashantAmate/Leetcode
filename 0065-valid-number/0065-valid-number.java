class Solution {
    public boolean isNumber(String s) {
        return s.matches("(?i)[+-]?((\\d+\\.?\\d*)|(\\.\\d+))(e[+-]?\\d+)?");
    }
}
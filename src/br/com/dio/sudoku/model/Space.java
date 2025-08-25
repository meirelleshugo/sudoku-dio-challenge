package br.com.dio.sudoku.model;

public class Space {

    private final boolean isFixed;
    private Integer actualValue;
    private final int expectedValue;

    public Space(final int expectedValue, final boolean isFixed) {
        this.expectedValue = expectedValue;
        this.isFixed = isFixed;
        if (isFixed) {
            this.actualValue = expectedValue;

        } else {
            this.actualValue = null;
        }
    }

    public boolean isFixed() {
        return isFixed;
    }

    public Integer getActualValue() {
        return actualValue;
    }

    public int getExpectedValue() {
        return expectedValue;
    }

    public void setActualValue(final Integer actualValue) {
        if (actualValue == null || actualValue < 1 || actualValue > 9) {
            throw new IllegalArgumentException("Only values between 1 and 9.");
        }
        if (isFixed) {
            throw new IllegalArgumentException("Fixed number position, try another position.");
        }

        this.actualValue = actualValue;
    }

    public void clearSpace() {
        if (!isFixed) {
            this.actualValue = null;
        }
    }
}

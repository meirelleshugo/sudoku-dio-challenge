package br.com.dio.sudoku.model;

import static br.com.dio.sudoku.model.GameStatusEnum.COMPLETE;
import static br.com.dio.sudoku.model.GameStatusEnum.INCOMPLETE;
import static br.com.dio.sudoku.model.GameStatusEnum.NON_STARTED;
import java.util.Collection;
import java.util.List;
import static java.util.Objects.isNull;
import static java.util.Objects.nonNull;

public class Board {

    private final List<List<Space>> spaces;

    public Board(List<List<Space>> spaces) {
        this.spaces = spaces;
    }

    public List<List<Space>> getSpaces() {
        return spaces;
    }

    public GameStatusEnum getGameStatus() {
        if (spaces.stream().flatMap(Collection::stream)
                .noneMatch(space -> !space.isFixed() && nonNull(space.getActualValue()))) {
            return NON_STARTED;
        }

        return spaces.stream()
                .flatMap(Collection::stream)
                .anyMatch(space -> isNull(space.getActualValue())) ? INCOMPLETE : COMPLETE;
    }

    public boolean hasError() {
        if (getGameStatus() == NON_STARTED) {
            return false;
        }

        return spaces.stream()
                .flatMap(Collection::stream)
                .anyMatch(space -> nonNull(space.getActualValue()) && !space.getActualValue().equals(space.getExpectedValue()));
    }

    public boolean changeSpaceValue(final int column, final int row, Integer value) {
        if (row < 0 || row >= spaces.size() || column < 0 || column >= spaces.get(row).size()) {
            throw new IndexOutOfBoundsException("Invalid row or column index.");
        }

        Space space = spaces.get(column).get(row);
        if (space.isFixed()) {
            return false; // Cannot change a fixed space
        }

        try {
            space.setActualValue(value);
            return true;
        } catch (IllegalArgumentException e) {
            return false; // Invalid value or fixed space
        }
    }

    public boolean clearValue(final int column, final int row) {
        var space = spaces.get(column).get(row);
        if (space.isFixed()) {
            return false;
        }

        space.clearSpace();
        return true;
    }

    public void resetGame() {
        spaces.forEach(row -> row.forEach(Space::clearSpace));
    }

    public boolean gameIsComplete() {
        return getGameStatus() == COMPLETE && !hasError();
    }
}

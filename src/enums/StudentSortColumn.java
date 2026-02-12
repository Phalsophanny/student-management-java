package enums;

public enum StudentSortColumn {
    ID("id"),
    NAME("name"),
    GENDER("gender"),
    AGE("age"),
    PHONE("phone"),
    GMAIL("gmail"),
    CREATED_DATE("createdDate"),
    UPDATED_DATE("updatedDate"),
    SCORE("score");

    private final String column;// column is name of value NAME...


    StudentSortColumn(String column) {
        this.column = column;
    }

    public String getColumn() {
        return column;
    }

}

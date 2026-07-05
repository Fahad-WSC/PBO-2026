package LoginGeneric.utils;

public class Result<T> {
    private final boolean isSuccess;
    private final String errorMessage;
    private final T data;

    public Result(T data) {
        this.isSuccess = true;
        this.errorMessage = null;
        this.data = data;
    }

    public Result(String errorMessage) {
        this.isSuccess = false;
        this.errorMessage = errorMessage;
        this.data = null;
    }

    public boolean isSuccess() {
        return isSuccess;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public T getData() {
        return data;
    }
}
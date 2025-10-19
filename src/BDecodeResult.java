import java.util.function.Consumer;

public class BDecodeResult<T> {
    T value;
    Exception exception;

    public BDecodeResult(T value) {
        this.value = value;
    }

    public BDecodeResult(Exception exception) {
        this.exception = exception;
    }

    public boolean isSuccess() {
        return exception == null;
    }

    public boolean isFailure() {
        return exception != null;
    }

    public T getValue() {
        return value;
    }

    public Exception getException() {
        return exception;
    }

    public BDecodeResult<T> ifSuccess(Consumer<T> consumer) {
        if (isSuccess())
            consumer.accept(value);
        return this;
    }

    public BDecodeResult<T> ifFailure(Consumer<Exception> consumer) {
        if (isFailure())
            consumer.accept(exception);
        return this;
    }

    public BDecodeResult<T> ifSuccessElse(Consumer<T> success, Runnable fail) {
        if (isSuccess())
            success.accept(value);
        else
            fail.run();

        return this;
    }
}

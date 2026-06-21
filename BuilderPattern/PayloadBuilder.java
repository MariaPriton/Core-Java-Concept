package BuilderPattern;

public class PayloadBuilder {
    private final String status;
    private final String message;
    private final Object data;
    private final long timestamp;

    // Private constructor
    private PayloadBuilder(Builder builder) {
        this.status = builder.status;
        this.message = builder.message;
        this.data = builder.data;
        this.timestamp = builder.timestamp;
    }

    // Static Builder class
    public static class Builder {
        private String status;
        private String message;
        private Object data;
        private long timestamp;

        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public Builder message(String message) {
            this.message = message;
            return this;
        }

        public Builder data(Object data) {
            this.data = data;
            return this;
        }

        public Builder timestamp(long timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        public PayloadBuilder build() {
            return new PayloadBuilder(this);
        }
    }
}

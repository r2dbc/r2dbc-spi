/*
 * Copyright 2017-2022 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package io.r2dbc.spi.test;

import io.r2dbc.spi.ColumnMetadata;
import io.r2dbc.spi.Nullability;
import io.r2dbc.spi.Type;

public final class MockColumnMetadata implements ColumnMetadata {

    @Nullable
    private final @org.jspecify.annotations.Nullable Class<?> javaType;

    private final Type type;

    private final String name;

    @Nullable
    private final @org.jspecify.annotations.Nullable Object nativeTypeMetadata;

    private final Nullability nullability;

    @Nullable
    private final @org.jspecify.annotations.Nullable Integer precision;

    @Nullable
    private final @org.jspecify.annotations.Nullable Integer scale;

    private MockColumnMetadata(@Nullable @org.jspecify.annotations.Nullable Class<?> javaType, Type type, String name, @Nullable @org.jspecify.annotations.Nullable Object nativeTypeMetadata, Nullability nullability, @Nullable @org.jspecify.annotations.Nullable Integer precision,
                               @Nullable @org.jspecify.annotations.Nullable Integer scale) {
        this.javaType = javaType;
        this.type = Assert.requireNonNull(type, "type must not be null");
        this.name = Assert.requireNonNull(name, "name must not be null");
        this.nativeTypeMetadata = nativeTypeMetadata;
        this.nullability = Assert.requireNonNull(nullability, "nullability must not be null");
        this.precision = precision;
        this.scale = scale;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static MockColumnMetadata empty() {
        return builder()
            .name("test-name")
            .nullability(Nullability.UNKNOWN)
            .build();
    }

    @Override
    @Nullable
    public @org.jspecify.annotations.Nullable Class<?> getJavaType() {
        return this.javaType;
    }

    @Override
    public Type getType() {
        return this.type;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    @Nullable
    public @org.jspecify.annotations.Nullable Object getNativeTypeMetadata() {
        return this.nativeTypeMetadata;
    }

    @Override
    public Nullability getNullability() {
        return this.nullability;
    }

    @Override
    @Nullable
    public @org.jspecify.annotations.Nullable Integer getPrecision() {
        return this.precision;
    }

    @Override
    @Nullable
    public @org.jspecify.annotations.Nullable Integer getScale() {
        return this.scale;
    }

    @Override
    public String toString() {
        return "MockColumnMetadata{" +
            "javaType=" + this.javaType +
            ", type=" + this.type +
            ", name='" + this.name + '\'' +
            ", nativeTypeMetadata=" + this.nativeTypeMetadata +
            ", nullability=" + this.nullability +
            ", precision=" + this.precision +
            ", scale=" + this.scale +
            '}';
    }

    public static final class Builder {

        @Nullable
        private @org.jspecify.annotations.Nullable Class<?> javaType;

        @Nullable
        private @org.jspecify.annotations.Nullable Type type;

        @Nullable
        private @org.jspecify.annotations.Nullable String name;

        @Nullable
        private @org.jspecify.annotations.Nullable Object nativeTypeMetadata;

        private Nullability nullability = Nullability.UNKNOWN;

        @Nullable
        private @org.jspecify.annotations.Nullable Integer precision;

        @Nullable
        private @org.jspecify.annotations.Nullable Integer scale;

        private Builder() {
        }

        @SuppressWarnings("NullAway")
        public MockColumnMetadata build() {
            return new MockColumnMetadata(this.javaType, this.type, this.name, this.nativeTypeMetadata, this.nullability, this.precision, this.scale);
        }

        public Builder javaType(Class<?> type) {
            this.javaType = Assert.requireNonNull(type, "javaType must not be null");
            if (this.type == null) {
                this.type = new Type.InferredType() {

                    @Override
                    public Class<?> getJavaType() {
                        return type;
                    }

                    @Override
                    public String getName() {
                        return type.getSimpleName();
                    }
                };
            }
            return this;
        }

        public Builder type(Type type) {
            this.type = Assert.requireNonNull(type, "type must not be null");
            return this;
        }

        public Builder name(String name) {
            this.name = Assert.requireNonNull(name, "name must not be null");
            return this;
        }

        public Builder nativeTypeMetadata(Object nativeTypeMetadata) {
            this.nativeTypeMetadata = Assert.requireNonNull(nativeTypeMetadata, "nativeTypeMetadata must not be null");
            return this;
        }

        public Builder nullability(Nullability nullability) {
            this.nullability = Assert.requireNonNull(nullability, "nullability must not be null");
            return this;
        }

        public Builder precision(Integer precision) {
            this.precision = Assert.requireNonNull(precision, "precision must not be null");
            return this;
        }

        public Builder scale(Integer precision) {
            this.scale = Assert.requireNonNull(precision, "scale must not be null");
            return this;
        }
    }

}

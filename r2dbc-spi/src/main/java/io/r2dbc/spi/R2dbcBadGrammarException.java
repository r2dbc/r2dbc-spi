/*
 * Copyright 2019-2022 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package io.r2dbc.spi;

/**
 * Exception thrown when the SQL statement has a problem in its syntax.
 */
public class R2dbcBadGrammarException extends R2dbcNonTransientException {

    /**
     * Creates a new {@link R2dbcBadGrammarException}.
     */
    public R2dbcBadGrammarException() {
        super();
    }

    /**
     * Creates a new {@link R2dbcBadGrammarException}.
     *
     * @param reason the reason for the error.  Set as the exception's message and retrieved with {@link #getMessage()}.
     */
    public R2dbcBadGrammarException(@Nullable @org.jspecify.annotations.Nullable String reason) {
        super(reason);
    }

    /**
     * Creates a new {@link R2dbcBadGrammarException}.
     *
     * @param reason   the reason for the error.  Set as the exception's message and retrieved with {@link #getMessage()}.
     * @param sqlState the "SQLState" string, which follows either the XOPEN SQLState conventions or the SQL:2003
     *                 conventions
     */
    public R2dbcBadGrammarException(@Nullable @org.jspecify.annotations.Nullable String reason, @Nullable @org.jspecify.annotations.Nullable String sqlState) {
        super(reason, sqlState);
    }

    /**
     * Creates a new {@link R2dbcBadGrammarException}.
     *
     * @param reason    the reason for the error.  Set as the exception's message and retrieved with {@link #getMessage()}.
     * @param sqlState  the "SQLState" string, which follows either the XOPEN SQLState conventions or the SQL:2003
     *                  conventions
     * @param errorCode a vendor-specific error code representing this failure
     */
    public R2dbcBadGrammarException(@Nullable @org.jspecify.annotations.Nullable String reason, @Nullable @org.jspecify.annotations.Nullable String sqlState, int errorCode) {
        super(reason, sqlState, errorCode);
    }

    /**
     * Creates a new {@link R2dbcBadGrammarException}.
     *
     * @param reason    the reason for the error.  Set as the exception's message and retrieved with {@link #getMessage()}.
     * @param sqlState  the "SQLState" string, which follows either the XOPEN SQLState conventions or the SQL:2003
     *                  conventions
     * @param errorCode a vendor-specific error code representing this failure
     * @param sql       the SQL statement that caused this error
     */
    public R2dbcBadGrammarException(@Nullable @org.jspecify.annotations.Nullable String reason, @Nullable @org.jspecify.annotations.Nullable String sqlState, int errorCode, @Nullable @org.jspecify.annotations.Nullable String sql) {
        super(reason, sqlState, errorCode, sql);
    }

    /**
     * Creates a new {@link R2dbcBadGrammarException}.
     *
     * @param reason    the reason for the error.  Set as the exception's message and retrieved with {@link #getMessage()}.
     * @param sqlState  the "SQLState" string, which follows either the XOPEN SQLState conventions or the SQL:2003
     *                  conventions
     * @param errorCode a vendor-specific error code representing this failure
     * @param sql       the SQL statement that caused this error
     * @param cause     the cause
     */
    public R2dbcBadGrammarException(@Nullable @org.jspecify.annotations.Nullable String reason, @Nullable @org.jspecify.annotations.Nullable String sqlState, int errorCode,
                                    @Nullable @org.jspecify.annotations.Nullable String sql, @Nullable @org.jspecify.annotations.Nullable Throwable cause) {
        super(reason, sqlState, errorCode, sql, cause);
    }

    /**
     * Creates a new {@link R2dbcBadGrammarException}.
     *
     * @param reason    the reason for the error.  Set as the exception's message and retrieved with {@link #getMessage()}.
     * @param sqlState  the "SQLState" string, which follows either the XOPEN SQLState conventions or the SQL:2003
     *                  conventions
     * @param errorCode a vendor-specific error code representing this failure
     * @param cause     the cause
     */
    public R2dbcBadGrammarException(@Nullable @org.jspecify.annotations.Nullable String reason, @Nullable @org.jspecify.annotations.Nullable String sqlState, int errorCode, @Nullable @org.jspecify.annotations.Nullable Throwable cause) {
        super(reason, sqlState, errorCode, cause);
    }

    /**
     * Creates a new {@link R2dbcBadGrammarException}.
     *
     * @param reason   the reason for the error.  Set as the exception's message and retrieved with {@link #getMessage()}.
     * @param sqlState the "SQLState" string, which follows either the XOPEN SQLState conventions or the SQL:2003
     *                 conventions
     * @param cause    the cause
     */
    public R2dbcBadGrammarException(@Nullable @org.jspecify.annotations.Nullable String reason, @Nullable @org.jspecify.annotations.Nullable String sqlState, @Nullable @org.jspecify.annotations.Nullable Throwable cause) {
        super(reason, sqlState, cause);
    }

    /**
     * Creates a new {@link R2dbcBadGrammarException}.
     *
     * @param reason the reason for the error.  Set as the exception's message and retrieved with {@link #getMessage()}.
     * @param cause  the cause
     */
    public R2dbcBadGrammarException(@Nullable @org.jspecify.annotations.Nullable String reason, @Nullable @org.jspecify.annotations.Nullable Throwable cause) {
        super(reason, cause);
    }

    /**
     * Creates a new {@link R2dbcBadGrammarException}.
     *
     * @param cause the cause
     */
    public R2dbcBadGrammarException(@Nullable @org.jspecify.annotations.Nullable Throwable cause) {
        super(cause);
    }

    /**
     * Returns the SQL that led to the problem (if known).
     *
     * @return the SQL
     * @see #getSql()
     */
    @Nullable
    public @org.jspecify.annotations.Nullable String getOffendingSql() {
        return super.getSql();
    }

}

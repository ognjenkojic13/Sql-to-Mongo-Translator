package query.rules;

import query.SqlQuery;

public interface Rule {
    String test(SqlQuery sql);
}

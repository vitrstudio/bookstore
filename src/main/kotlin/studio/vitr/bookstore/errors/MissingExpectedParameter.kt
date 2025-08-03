package studio.vitr.bookstore.errors

class MissingExpectedParameter(param: String): Error("missing expected $param")
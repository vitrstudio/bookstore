package studio.vitr.bookstore.errors

class InvalidParameter(param: String): Error("invalid $param")
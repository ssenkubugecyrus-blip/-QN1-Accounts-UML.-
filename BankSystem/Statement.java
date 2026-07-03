/**
 * Statement.java
 *
 * «interface» Statement
 * ----------------------
 * Declares the contract that any statement-producing class must fulfil.
 * In the diagram, Account realizes (implements) this interface, shown
 * with a dashed line and hollow triangle pointing at Statement.
 */
public interface Statement {
    // +generateStatement(): String  (interface methods are implicitly public abstract)
    String generateStatement();
}

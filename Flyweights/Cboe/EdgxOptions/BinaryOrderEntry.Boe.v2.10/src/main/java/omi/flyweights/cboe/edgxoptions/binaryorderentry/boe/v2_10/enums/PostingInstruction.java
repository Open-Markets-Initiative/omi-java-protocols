package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.enums;

/**
 * Posting Instruction
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PostingInstruction {

    /**
     * Post Only
     */
    POST_ONLY('P'),

    /**
     * Book Only
     */
    BOOK_ONLY('B'),

    /**
     * Book Only No Slide
     */
    BOOK_ONLY_NO_SLIDE('N'),

    /**
     * Post Only No Slide
     */
    POST_ONLY_NO_SLIDE('R');

    private static final PostingInstruction[] BY_WIRE = new PostingInstruction[256];

    static {
        for (PostingInstruction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PostingInstruction(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static PostingInstruction get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}

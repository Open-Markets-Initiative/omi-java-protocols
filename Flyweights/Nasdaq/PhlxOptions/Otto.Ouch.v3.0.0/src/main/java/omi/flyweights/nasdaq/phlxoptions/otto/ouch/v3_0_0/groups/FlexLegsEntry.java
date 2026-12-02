package omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.groups;

import omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.types.Flyweight;

/**
 * One entry of Flex Legs.
 *
 * <p>
 * Leg Definitions (1-10) of Order Accepted (Long Form); leg prices are not echoed
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class FlexLegsEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public FlexLegsEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}

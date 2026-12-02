package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.groups;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.types.TextView;

/**
 * One entry of Allocation Cancelled.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class AllocationCancelledEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * Where {@link #clOrdId()} starts, from the entry's start.
     */
    public static final int CL_ORD_ID_OFFSET = 0;

    /**
     * Where {@link #giveUpFirmId()} starts, from the entry's start.
     */
    public static final int GIVE_UP_FIRM_ID_OFFSET = 20;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView giveUpFirmIdView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public AllocationCancelledEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * ID chosen by the client
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * For the Agency Side, this field must equal the value of ClearingFirm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView giveUpFirmId() {
        return giveUpFirmIdView.wrap(buffer, offset + GIVE_UP_FIRM_ID_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("clOrdId=").append(clOrdId());
        builder.append(", giveUpFirmId=").append(giveUpFirmId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}

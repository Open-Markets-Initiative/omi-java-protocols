package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Codec;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Message;

/**
 * Represents the AccruedInterestTableEntry message from the SnapshotFullDepth protocol.
 *
 * <p>
 * Message describing an accrued interest table entry
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AccruedInterestTableEntry extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Accrued Interest Table Entry";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #productId()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OFFSET = 0;

    /**
     * Where {@link #accruedInterestTableEntryDate()} starts, from the message's start.
     */
    public static final int ACCRUED_INTEREST_TABLE_ENTRY_DATE_OFFSET = 4;

    /**
     * Where {@link #accruedInterestTableEntryValue()} starts, from the message's start.
     */
    public static final int ACCRUED_INTEREST_TABLE_ENTRY_VALUE_OFFSET = 8;

    /**
     * The decimal places of {@link #accruedInterestTableEntryValue()}: its raw integer is the value times ten to this power.
     */
    public static final int ACCRUED_INTEREST_TABLE_ENTRY_VALUE_DECIMALS = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AccruedInterestTableEntry() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Reference to financial product definition
     *
     * @return the value
     */
    public long productId() {
        return Codec.getIntLE(buffer, offset + PRODUCT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Accrued interest table entry date
     *
     * @return the value
     */
    public long accruedInterestTableEntryDate() {
        return Codec.getIntLE(buffer, offset + ACCRUED_INTEREST_TABLE_ENTRY_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Accrued interest table entry value
     *
     * @return the raw integer, the value times ten to the power of ACCRUED_INTEREST_TABLE_ENTRY_VALUE_DECIMALS
     */
    public long accruedInterestTableEntryValue() {
        return Codec.getLongLE(buffer, offset + ACCRUED_INTEREST_TABLE_ENTRY_VALUE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("productId=").append(productId());
        builder.append(", accruedInterestTableEntryDate=").append(accruedInterestTableEntryDate());
        builder.append(", accruedInterestTableEntryValue=").append(accruedInterestTableEntryValue());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}

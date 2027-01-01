package omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_25.groups;

import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_25.enums.AckType;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_25.enums.ReasonCode;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_25.enums.SideU;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_25.enums.WorkingAwayFromDisplay;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_25.types.Codec;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_25.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Quote Ack With Id Group.
 *
 * <p>
 * Quote acknowledgment structure including OrderID for Bulk Quote acknowledgments
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class QuoteAckWithIdGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 29;

    /**
     * Where {@link #seriesIndex()} starts, from the entry's start.
     */
    public static final int SERIES_INDEX_OFFSET = 0;

    /**
     * Where {@link #sideU()} starts, from the entry's start.
     */
    public static final int SIDE_U_OFFSET = 4;

    /**
     * Where {@link #ackType()} starts, from the entry's start.
     */
    public static final int ACK_TYPE_OFFSET = 5;

    /**
     * Where {@link #price()} starts, from the entry's start.
     */
    public static final int PRICE_OFFSET = 6;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #quantity()} starts, from the entry's start.
     */
    public static final int QUANTITY_OFFSET = 14;

    /**
     * Where {@link #reasonCode()} starts, from the entry's start.
     */
    public static final int REASON_CODE_OFFSET = 18;

    /**
     * Where {@link #workingAwayFromDisplay()} starts, from the entry's start.
     */
    public static final int WORKING_AWAY_FROM_DISPLAY_OFFSET = 20;

    /**
     * Where {@link #orderId()} starts, from the entry's start.
     */
    public static final int ORDER_ID_OFFSET = 21;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public QuoteAckWithIdGroupEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Points the entry at the bytes its list holds, before the list steps it from entry to entry.
     *
     * @param buffer the bytes holding the entries
     */
    void attach(DirectBuffer buffer) {
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
    }

    /**
     * Points the entry at the next one its list walks, in the bytes {@link #attach} gave it, without the checks of
     * {@link #wrap(DirectBuffer, int, int)}: the list checked that every entry lies inside the bytes when it was wrapped.
     *
     * @param offset where the entry starts
     */
    void step(int offset) {
        this.offset = offset;
        this.end = offset + BYTE_LENGTH;
    }

    /**
     * Options series index used for order entry
     *
     * @return the value
     */
    public long seriesIndex() {
        return Codec.getIntLE(buffer, offset + SERIES_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Optional side change; zero indicates no change
     *
     * @return the value, or null when the protocol declares none for {@link #sideURaw()}
     */
    public SideU sideU() {
        return SideU.get(sideURaw());
    }

    /**
     * Optional side change; zero indicates no change
     *
     * @return the value as it was sent
     */
    public short sideURaw() {
        return (short) (buffer.getByte(offset + SIDE_U_OFFSET) & 0xFF);
    }

    /**
     * Acknowledgement event type
     *
     * @return the value, or null when the protocol declares none for {@link #ackTypeRaw()}
     */
    public AckType ackType() {
        return AckType.get(ackTypeRaw());
    }

    /**
     * Acknowledgement event type
     *
     * @return the value as it was sent
     */
    public short ackTypeRaw() {
        return (short) (buffer.getByte(offset + ACK_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Order price; net limit price for complex orders
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Quote quantity
     *
     * @return the value
     */
    public long quantity() {
        return Codec.getIntLE(buffer, offset + QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Matching engine reason code qualifying the event
     *
     * @return the value, or null when the protocol declares none for {@link #reasonCodeRaw()}
     */
    public ReasonCode reasonCode() {
        return ReasonCode.get(reasonCodeRaw());
    }

    /**
     * Matching engine reason code qualifying the event
     *
     * @return the value as it was sent
     */
    public int reasonCodeRaw() {
        return Codec.getShortLE(buffer, offset + REASON_CODE_OFFSET) & 0xFFFF;
    }

    /**
     * Indicates whether working price differs from display price
     *
     * @return the value, or null when the protocol declares none for {@link #workingAwayFromDisplayRaw()}
     */
    public WorkingAwayFromDisplay workingAwayFromDisplay() {
        return WorkingAwayFromDisplay.get(workingAwayFromDisplayRaw());
    }

    /**
     * Indicates whether working price differs from display price
     *
     * @return the value as it was sent
     */
    public short workingAwayFromDisplayRaw() {
        return (short) (buffer.getByte(offset + WORKING_AWAY_FROM_DISPLAY_OFFSET) & 0xFF);
    }

    /**
     * Exchange-assigned identifier of the most recent order
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("seriesIndex=").append(seriesIndex());
        SideU sideU = sideU();
        if (sideU == null) {
            builder.append(", sideU=").append(sideURaw());
        }
        else {
            builder.append(", sideU=").append(sideU.name());
        }
        AckType ackType = ackType();
        if (ackType == null) {
            builder.append(", ackType=").append(ackTypeRaw());
        }
        else {
            builder.append(", ackType=").append(ackType.name());
        }
        builder.append(", price=").append(price());
        builder.append(", quantity=").append(quantity());
        ReasonCode reasonCode = reasonCode();
        if (reasonCode == null) {
            builder.append(", reasonCode=").append(reasonCodeRaw());
        }
        else {
            builder.append(", reasonCode=").append(reasonCode.name());
        }
        WorkingAwayFromDisplay workingAwayFromDisplay = workingAwayFromDisplay();
        if (workingAwayFromDisplay == null) {
            builder.append(", workingAwayFromDisplay=").append(workingAwayFromDisplayRaw());
        }
        else {
            builder.append(", workingAwayFromDisplay=").append(workingAwayFromDisplay.name());
        }
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}

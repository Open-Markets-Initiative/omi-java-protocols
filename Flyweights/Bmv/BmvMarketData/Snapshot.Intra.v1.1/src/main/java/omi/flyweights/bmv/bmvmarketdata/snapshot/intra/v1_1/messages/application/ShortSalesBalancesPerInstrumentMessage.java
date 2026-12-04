package omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Message;

/**
 * Represents the ShortSalesBalancesPerInstrumentMessage message from the Snapshot protocol.
 *
 * <p>
 * Short sales balances per instrument
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ShortSalesBalancesPerInstrumentMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Short Sales Balances Per Instrument Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 44;

    /**
     * Where {@link #instrumentNumber()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NUMBER_OFFSET = 0;

    /**
     * Where {@link #date()} starts, from the message's start.
     */
    public static final int DATE_OFFSET = 4;

    /**
     * Where {@link #previousBalance()} starts, from the message's start.
     */
    public static final int PREVIOUS_BALANCE_OFFSET = 12;

    /**
     * Where {@link #amountTraded()} starts, from the message's start.
     */
    public static final int AMOUNT_TRADED_OFFSET = 20;

    /**
     * Where {@link #buybacks()} starts, from the message's start.
     */
    public static final int BUYBACKS_OFFSET = 28;

    /**
     * Where {@link #currentBalance()} starts, from the message's start.
     */
    public static final int CURRENT_BALANCE_OFFSET = 36;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ShortSalesBalancesPerInstrumentMessage() {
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
     * Always zero
     *
     * @return the value
     */
    public int instrumentNumber() {
        return Codec.getIntBE(buffer, offset + INSTRUMENT_NUMBER_OFFSET);
    }

    /**
     * Date for the addition of order
     *
     * @return the value
     */
    public long date() {
        return Codec.getLongBE(buffer, offset + DATE_OFFSET);
    }

    /**
     * Previous Balance
     *
     * @return the value
     */
    public long previousBalance() {
        return Codec.getLongBE(buffer, offset + PREVIOUS_BALANCE_OFFSET);
    }

    /**
     * Amount Traded
     *
     * @return the value
     */
    public long amountTraded() {
        return Codec.getLongBE(buffer, offset + AMOUNT_TRADED_OFFSET);
    }

    /**
     * Buybacks
     *
     * @return the value
     */
    public long buybacks() {
        return Codec.getLongBE(buffer, offset + BUYBACKS_OFFSET);
    }

    /**
     * Current Balance
     *
     * @return the value
     */
    public long currentBalance() {
        return Codec.getLongBE(buffer, offset + CURRENT_BALANCE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentNumber=").append(instrumentNumber());
        builder.append(", date=").append(date());
        builder.append(", previousBalance=").append(previousBalance());
        builder.append(", amountTraded=").append(amountTraded());
        builder.append(", buybacks=").append(buybacks());
        builder.append(", currentBalance=").append(currentBalance());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}

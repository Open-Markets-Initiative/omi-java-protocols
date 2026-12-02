package omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.messages.application;

import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.enums.CurrentInsideImbalanceSide;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.enums.MocSharesUnmatched;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.types.Codec;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.types.Flyweight;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.types.Message;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.types.TextView;

/**
 * Represents the ImbalanceMessage message from the Retransmission protocol.
 *
 * <p>
 * Appears in the TCP spin response payload. Not available in the Overnight TradingSession.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ImbalanceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Imbalance Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 52;

    /**
     * Where {@link #time()} starts, from the message's start.
     */
    public static final int TIME_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 4;

    /**
     * Where {@link #currentInsidePairedShares()} starts, from the message's start.
     */
    public static final int CURRENT_INSIDE_PAIRED_SHARES_OFFSET = 18;

    /**
     * Where {@link #currentInsideClosingPrice()} starts, from the message's start.
     */
    public static final int CURRENT_INSIDE_CLOSING_PRICE_OFFSET = 22;

    /**
     * The decimal places of {@link #currentInsideClosingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CURRENT_INSIDE_CLOSING_PRICE_DECIMALS = 6;

    /**
     * Where {@link #currentInsideImbalanceQuantity()} starts, from the message's start.
     */
    public static final int CURRENT_INSIDE_IMBALANCE_QUANTITY_OFFSET = 30;

    /**
     * Where {@link #currentInsideImbalanceSide()} starts, from the message's start.
     */
    public static final int CURRENT_INSIDE_IMBALANCE_SIDE_OFFSET = 34;

    /**
     * Where {@link #fullClosingPrice()} starts, from the message's start.
     */
    public static final int FULL_CLOSING_PRICE_OFFSET = 35;

    /**
     * The decimal places of {@link #fullClosingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int FULL_CLOSING_PRICE_DECIMALS = 6;

    /**
     * Where {@link #ocioOnlyClosingPrice()} starts, from the message's start.
     */
    public static final int OCIO_ONLY_CLOSING_PRICE_OFFSET = 43;

    /**
     * The decimal places of {@link #ocioOnlyClosingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int OCIO_ONLY_CLOSING_PRICE_DECIMALS = 6;

    /**
     * Where {@link #mocSharesUnmatched()} starts, from the message's start.
     */
    public static final int MOC_SHARES_UNMATCHED_OFFSET = 51;

    private final TextView symbolView = new TextView(14, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ImbalanceMessage() {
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
     * Milliseconds from midnight.
     *
     * @return the value
     */
    public long time() {
        return Codec.getIntBE(buffer, offset + TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Ticker symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Number of OC and IO shares that would be matched at the Current Inside Closing Price.
     *
     * @return the value
     */
    public long currentInsidePairedShares() {
        return Codec.getIntBE(buffer, offset + CURRENT_INSIDE_PAIRED_SHARES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The calculated closing price without Day / extended Day orders, bounded by the inside. The long value represents the price scaled by 1,000,000 (6 decimal places).
     *
     * @return the raw integer, the value times ten to the power of CURRENT_INSIDE_CLOSING_PRICE_DECIMALS
     */
    public long currentInsideClosingPrice() {
        return Codec.getLongBE(buffer, offset + CURRENT_INSIDE_CLOSING_PRICE_OFFSET);
    }

    /**
     * Number of marketable OC and IO shares that would be left unmatched at the Current Inside Closing Price.
     *
     * @return the value
     */
    public long currentInsideImbalanceQuantity() {
        return Codec.getIntBE(buffer, offset + CURRENT_INSIDE_IMBALANCE_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Buy or sell side of the Current Inside Imbalance Quantity.
     *
     * @return the value, or null when the protocol declares none for {@link #currentInsideImbalanceSideRaw()}
     */
    public CurrentInsideImbalanceSide currentInsideImbalanceSide() {
        return CurrentInsideImbalanceSide.get(currentInsideImbalanceSideRaw());
    }

    /**
     * Buy or sell side of the Current Inside Imbalance Quantity.
     *
     * @return the value as it was sent
     */
    public char currentInsideImbalanceSideRaw() {
        return (char) (buffer.getByte(offset + CURRENT_INSIDE_IMBALANCE_SIDE_OFFSET) & 0xFF);
    }

    /**
     * The calculated closing price. The long value represents the price scaled by 1,000,000 (6 decimal places).
     *
     * @return the raw integer, the value times ten to the power of FULL_CLOSING_PRICE_DECIMALS
     */
    public long fullClosingPrice() {
        return Codec.getLongBE(buffer, offset + FULL_CLOSING_PRICE_OFFSET);
    }

    /**
     * The calculated closing price without Day / extended Day orders. The long value represents the price scaled by 1,000,000 (6 decimal places).
     *
     * @return the raw integer, the value times ten to the power of OCIO_ONLY_CLOSING_PRICE_DECIMALS
     */
    public long ocioOnlyClosingPrice() {
        return Codec.getLongBE(buffer, offset + OCIO_ONLY_CLOSING_PRICE_OFFSET);
    }

    /**
     * Indicates if any MOC shares are left unmatched.
     *
     * @return the value, or null when the protocol declares none for {@link #mocSharesUnmatchedRaw()}
     */
    public MocSharesUnmatched mocSharesUnmatched() {
        return MocSharesUnmatched.get(mocSharesUnmatchedRaw());
    }

    /**
     * Indicates if any MOC shares are left unmatched.
     *
     * @return the value as it was sent
     */
    public char mocSharesUnmatchedRaw() {
        return (char) (buffer.getByte(offset + MOC_SHARES_UNMATCHED_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("time=").append(time());
        builder.append(", symbol=").append(symbol());
        builder.append(", currentInsidePairedShares=").append(currentInsidePairedShares());
        builder.append(", currentInsideClosingPrice=").append(Long.toUnsignedString(currentInsideClosingPrice()));
        builder.append(", currentInsideImbalanceQuantity=").append(currentInsideImbalanceQuantity());
        CurrentInsideImbalanceSide currentInsideImbalanceSide = currentInsideImbalanceSide();
        if (currentInsideImbalanceSide == null) {
            builder.append(", currentInsideImbalanceSide=").append(currentInsideImbalanceSideRaw());
        }
        else {
            builder.append(", currentInsideImbalanceSide=").append(currentInsideImbalanceSide.name());
        }
        builder.append(", fullClosingPrice=").append(Long.toUnsignedString(fullClosingPrice()));
        builder.append(", ocioOnlyClosingPrice=").append(Long.toUnsignedString(ocioOnlyClosingPrice()));
        MocSharesUnmatched mocSharesUnmatched = mocSharesUnmatched();
        if (mocSharesUnmatched == null) {
            builder.append(", mocSharesUnmatched=").append(mocSharesUnmatchedRaw());
        }
        else {
            builder.append(", mocSharesUnmatched=").append(mocSharesUnmatched.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}

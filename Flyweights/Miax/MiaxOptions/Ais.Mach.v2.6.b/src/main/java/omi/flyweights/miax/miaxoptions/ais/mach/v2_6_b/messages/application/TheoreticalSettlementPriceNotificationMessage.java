package omi.flyweights.miax.miaxoptions.ais.mach.v2_6_b.messages.application;

import omi.flyweights.miax.miaxoptions.ais.mach.v2_6_b.types.Codec;
import omi.flyweights.miax.miaxoptions.ais.mach.v2_6_b.types.Flyweight;
import omi.flyweights.miax.miaxoptions.ais.mach.v2_6_b.types.Message;
import omi.flyweights.miax.miaxoptions.ais.mach.v2_6_b.types.TextView;

/**
 * Represents the TheoreticalSettlementPriceNotificationMessage message from the Ais protocol.
 *
 * <p>
 * This message format will be used to notify firms of the Theoretical Settlement Price, on the settlement day, until the Final Settlement Price is determined.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TheoreticalSettlementPriceNotificationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Theoretical Settlement Price Notification Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #settlementSymbol()} starts, from the message's start.
     */
    public static final int SETTLEMENT_SYMBOL_OFFSET = 4;

    /**
     * Where {@link #theoreticalSettlementPrice()} starts, from the message's start.
     */
    public static final int THEORETICAL_SETTLEMENT_PRICE_OFFSET = 12;

    /**
     * The decimal places of {@link #theoreticalSettlementPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int THEORETICAL_SETTLEMENT_PRICE_DECIMALS = 2;

    private final TextView settlementSymbolView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TheoreticalSettlementPriceNotificationMessage() {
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
     * Time at which this product is added/updated on MIAX system today.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntLE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Settlement Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView settlementSymbol() {
        return settlementSymbolView.wrap(buffer, offset + SETTLEMENT_SYMBOL_OFFSET);
    }

    /**
     * Settlement Symbol
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long settlementSymbolRaw() {
        return Codec.getLongBE(buffer, offset + SETTLEMENT_SYMBOL_OFFSET);
    }

    /**
     * Theoretical Settlement Price
     *
     * @return the raw integer, the value times ten to the power of THEORETICAL_SETTLEMENT_PRICE_DECIMALS
     */
    public long theoreticalSettlementPrice() {
        return Codec.getIntLE(buffer, offset + THEORETICAL_SETTLEMENT_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", settlementSymbol=").append(settlementSymbol());
        builder.append(", theoreticalSettlementPrice=").append(theoreticalSettlementPrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}

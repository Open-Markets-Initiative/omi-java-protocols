package omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.messages.application;

import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums.CrossType;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.types.Codec;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.types.Flyweight;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.types.Message;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.types.TextView;

/**
 * Represents the CrossBtfCancelRequestMessage message from the NativeTradingGateway protocol.
 *
 * <p>
 * Allows the client to cancel a Committed BTF pre-arranged Trade.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CrossBtfCancelRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Cross Btf Cancel Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 125;

    /**
     * Where {@link #crossId()} starts, from the message's start.
     */
    public static final int CROSS_ID_OFFSET = 0;

    /**
     * Where {@link #originalCrossId()} starts, from the message's start.
     */
    public static final int ORIGINAL_CROSS_ID_OFFSET = 20;

    /**
     * Where {@link #crossType()} starts, from the message's start.
     */
    public static final int CROSS_TYPE_OFFSET = 40;

    /**
     * Where {@link #buySideOriginalClOrdId()} starts, from the message's start.
     */
    public static final int BUY_SIDE_ORIGINAL_CL_ORD_ID_OFFSET = 41;

    /**
     * Where {@link #buySideOrderQuantity()} starts, from the message's start.
     */
    public static final int BUY_SIDE_ORDER_QUANTITY_OFFSET = 61;

    /**
     * Where {@link #sellSideOriginalClOrdId()} starts, from the message's start.
     */
    public static final int SELL_SIDE_ORIGINAL_CL_ORD_ID_OFFSET = 69;

    /**
     * Where {@link #sellSideOrderQuantity()} starts, from the message's start.
     */
    public static final int SELL_SIDE_ORDER_QUANTITY_OFFSET = 89;

    /**
     * Where {@link #mtfCommonSymbol()} starts, from the message's start.
     */
    public static final int MTF_COMMON_SYMBOL_OFFSET = 97;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 105;

    private final TextView crossIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView originalCrossIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView buySideOriginalClOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView sellSideOriginalClOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView mtfCommonSymbolView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView clientOrderIdView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CrossBtfCancelRequestMessage() {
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
     * An identifier of the BTF pre-arranged Trade.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView crossId() {
        return crossIdView.wrap(buffer, offset + CROSS_ID_OFFSET);
    }

    /**
     * Cross ID of the BTF being cancelled.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView originalCrossId() {
        return originalCrossIdView.wrap(buffer, offset + ORIGINAL_CROSS_ID_OFFSET);
    }

    /**
     * The type of the BTF pre-arranged Trade.
     *
     * @return the value, or null when the protocol declares none for {@link #crossTypeRaw()}
     */
    public CrossType crossType() {
        return CrossType.get(crossTypeRaw());
    }

    /**
     * The type of the BTF pre-arranged Trade.
     *
     * @return the value as it was sent
     */
    public short crossTypeRaw() {
        return (short) (buffer.getByte(offset + CROSS_TYPE_OFFSET) & 0xFF);
    }

    /**
     * The Buy Side ClOrdID of the BTF pre-arranged Trade to be cancelled.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView buySideOriginalClOrdId() {
        return buySideOriginalClOrdIdView.wrap(buffer, offset + BUY_SIDE_ORIGINAL_CL_ORD_ID_OFFSET);
    }

    /**
     * Total quantity of the BTF pre-arranged Trade.
     *
     * @return the value
     */
    public int buySideOrderQuantity() {
        return Codec.getIntLE(buffer, offset + BUY_SIDE_ORDER_QUANTITY_OFFSET);
    }

    /**
     * The Sell Side ClOrdID of the BTF pre-arranged Trade to be cancelled.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sellSideOriginalClOrdId() {
        return sellSideOriginalClOrdIdView.wrap(buffer, offset + SELL_SIDE_ORIGINAL_CL_ORD_ID_OFFSET);
    }

    /**
     * Total quantity of the BTF pre-arranged Trade.
     *
     * @return the value
     */
    public int sellSideOrderQuantity() {
        return Codec.getIntLE(buffer, offset + SELL_SIDE_ORDER_QUANTITY_OFFSET);
    }

    /**
     * MTF Common Symbol of the instrument.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mtfCommonSymbol() {
        return mtfCommonSymbolView.wrap(buffer, offset + MTF_COMMON_SYMBOL_OFFSET);
    }

    /**
     * MTF Common Symbol of the instrument.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mtfCommonSymbolRaw() {
        return Codec.getLongBE(buffer, offset + MTF_COMMON_SYMBOL_OFFSET);
    }

    /**
     * Participant specified identifier of the rejected message if it is available.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientOrderId() {
        return clientOrderIdView.wrap(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("crossId=").append(crossId());
        builder.append(", originalCrossId=").append(originalCrossId());
        CrossType crossType = crossType();
        if (crossType == null) {
            builder.append(", crossType=").append(crossTypeRaw());
        }
        else {
            builder.append(", crossType=").append(crossType.name());
        }
        builder.append(", buySideOriginalClOrdId=").append(buySideOriginalClOrdId());
        builder.append(", buySideOrderQuantity=").append(buySideOrderQuantity());
        builder.append(", sellSideOriginalClOrdId=").append(sellSideOriginalClOrdId());
        builder.append(", sellSideOrderQuantity=").append(sellSideOrderQuantity());
        builder.append(", mtfCommonSymbol=").append(mtfCommonSymbol());
        builder.append(", clientOrderId=").append(clientOrderId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}

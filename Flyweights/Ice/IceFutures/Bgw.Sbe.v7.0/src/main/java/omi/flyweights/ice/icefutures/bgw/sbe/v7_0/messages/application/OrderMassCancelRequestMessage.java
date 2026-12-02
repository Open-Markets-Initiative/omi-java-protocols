package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application;

import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.MassCancelRequestType;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.OrdTypeOptional;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.SideOptional;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.TimeInForceOptional;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Codec;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Flyweight;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Message;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.TextView;

/**
 * Represents the OrderMassCancelRequestMessage message from the Bgw protocol.
 *
 * <p>
 * OrderMassCancelRequestMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderMassCancelRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Mass Cancel Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 89;

    /**
     * Where {@link #originatorUserId()} starts, from the message's start.
     */
    public static final int ORIGINATOR_USER_ID_OFFSET = 0;

    /**
     * Where {@link #ordTypeOptional()} starts, from the message's start.
     */
    public static final int ORD_TYPE_OPTIONAL_OFFSET = 20;

    /**
     * Where {@link #sideOptional()} starts, from the message's start.
     */
    public static final int SIDE_OPTIONAL_OFFSET = 21;

    /**
     * Where {@link #symbolOptional()} starts, from the message's start.
     */
    public static final int SYMBOL_OPTIONAL_OFFSET = 22;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 26;

    /**
     * Where {@link #marketTypeIDOptional()} starts, from the message's start.
     */
    public static final int MARKET_TYPE_ID_OPTIONAL_OFFSET = 34;

    /**
     * Where {@link #priceOptional()} starts, from the message's start.
     */
    public static final int PRICE_OPTIONAL_OFFSET = 38;

    /**
     * The decimal places of {@link #priceOptional()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_OPTIONAL_DECIMALS = 9;

    /**
     * Where {@link #massCancelRequestType()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_REQUEST_TYPE_OFFSET = 46;

    /**
     * Where {@link #timeInForceOptional()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OPTIONAL_OFFSET = 47;

    /**
     * Where {@link #onBehalfOfSubIDOptional()} starts, from the message's start.
     */
    public static final int ON_BEHALF_OF_SUB_ID_OPTIONAL_OFFSET = 48;

    private final TextView originatorUserIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView onBehalfOfSubIDOptionalView = new TextView(41, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderMassCancelRequestMessage() {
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
     * originatorUserID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView originatorUserId() {
        return originatorUserIdView.wrap(buffer, offset + ORIGINATOR_USER_ID_OFFSET);
    }

    /**
     * ordType
     *
     * @return the value, or null when the protocol declares none for {@link #ordTypeOptionalRaw()}
     */
    public OrdTypeOptional ordTypeOptional() {
        return OrdTypeOptional.get(ordTypeOptionalRaw());
    }

    /**
     * ordType
     *
     * @return the value as it was sent
     */
    public short ordTypeOptionalRaw() {
        return (short) (buffer.getByte(offset + ORD_TYPE_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * side
     *
     * @return the value, or null when the protocol declares none for {@link #sideOptionalRaw()}
     */
    public SideOptional sideOptional() {
        return SideOptional.get(sideOptionalRaw());
    }

    /**
     * side
     *
     * @return the value as it was sent
     */
    public short sideOptionalRaw() {
        return (short) (buffer.getByte(offset + SIDE_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * symbol
     *
     * @return the value
     */
    public int symbolOptional() {
        return Codec.getIntLE(buffer, offset + SYMBOL_OPTIONAL_OFFSET);
    }

    /**
     * clOrdID
     *
     * @return the value
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * marketTypeID
     *
     * @return the value
     */
    public int marketTypeIDOptional() {
        return Codec.getIntLE(buffer, offset + MARKET_TYPE_ID_OPTIONAL_OFFSET);
    }

    /**
     * price
     *
     * @return the raw integer, the value times ten to the power of PRICE_OPTIONAL_DECIMALS
     */
    public long priceOptional() {
        return Codec.getLongLE(buffer, offset + PRICE_OPTIONAL_OFFSET);
    }

    /**
     * massCancelRequestType
     *
     * @return the value, or null when the protocol declares none for {@link #massCancelRequestTypeRaw()}
     */
    public MassCancelRequestType massCancelRequestType() {
        return MassCancelRequestType.get(massCancelRequestTypeRaw());
    }

    /**
     * massCancelRequestType
     *
     * @return the value as it was sent
     */
    public short massCancelRequestTypeRaw() {
        return (short) (buffer.getByte(offset + MASS_CANCEL_REQUEST_TYPE_OFFSET) & 0xFF);
    }

    /**
     * timeInForce
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceOptionalRaw()}
     */
    public TimeInForceOptional timeInForceOptional() {
        return TimeInForceOptional.get(timeInForceOptionalRaw());
    }

    /**
     * timeInForce
     *
     * @return the value as it was sent
     */
    public short timeInForceOptionalRaw() {
        return (short) (buffer.getByte(offset + TIME_IN_FORCE_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * onBehalfOfSubID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView onBehalfOfSubIDOptional() {
        return onBehalfOfSubIDOptionalView.wrap(buffer, offset + ON_BEHALF_OF_SUB_ID_OPTIONAL_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("originatorUserId=").append(originatorUserId());
        OrdTypeOptional ordTypeOptional = ordTypeOptional();
        if (ordTypeOptional == null) {
            builder.append(", ordTypeOptional=").append(ordTypeOptionalRaw());
        }
        else {
            builder.append(", ordTypeOptional=").append(ordTypeOptional.name());
        }
        SideOptional sideOptional = sideOptional();
        if (sideOptional == null) {
            builder.append(", sideOptional=").append(sideOptionalRaw());
        }
        else {
            builder.append(", sideOptional=").append(sideOptional.name());
        }
        builder.append(", symbolOptional=").append(symbolOptional());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", marketTypeIDOptional=").append(marketTypeIDOptional());
        builder.append(", priceOptional=").append(priceOptional());
        MassCancelRequestType massCancelRequestType = massCancelRequestType();
        if (massCancelRequestType == null) {
            builder.append(", massCancelRequestType=").append(massCancelRequestTypeRaw());
        }
        else {
            builder.append(", massCancelRequestType=").append(massCancelRequestType.name());
        }
        TimeInForceOptional timeInForceOptional = timeInForceOptional();
        if (timeInForceOptional == null) {
            builder.append(", timeInForceOptional=").append(timeInForceOptionalRaw());
        }
        else {
            builder.append(", timeInForceOptional=").append(timeInForceOptional.name());
        }
        builder.append(", onBehalfOfSubIDOptional=").append(onBehalfOfSubIDOptional());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}

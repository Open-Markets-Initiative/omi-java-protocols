package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application;

import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.SideOptional;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Codec;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Flyweight;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Message;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.TextView;

/**
 * Represents the QuoteRequestMessage message from the Bgw protocol.
 *
 * <p>
 * QuoteRequestMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 182;

    /**
     * Where {@link #originatorUserId()} starts, from the message's start.
     */
    public static final int ORIGINATOR_USER_ID_OFFSET = 0;

    /**
     * Where {@link #sideOptional()} starts, from the message's start.
     */
    public static final int SIDE_OPTIONAL_OFFSET = 20;

    /**
     * Where {@link #orderQtyOptional()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OPTIONAL_OFFSET = 21;

    /**
     * The decimal places of {@link #orderQtyOptional()}: its raw integer is the value times ten to this power.
     */
    public static final int ORDER_QTY_OPTIONAL_DECIMALS = 9;

    /**
     * Where {@link #rfqReqId()} starts, from the message's start.
     */
    public static final int RFQ_REQ_ID_OFFSET = 29;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 37;

    /**
     * Where {@link #clearingFirmOptional()} starts, from the message's start.
     */
    public static final int CLEARING_FIRM_OPTIONAL_OFFSET = 41;

    /**
     * Where {@link #clearingAccountOptional()} starts, from the message's start.
     */
    public static final int CLEARING_ACCOUNT_OPTIONAL_OFFSET = 45;

    /**
     * Where {@link #onBehalfOfCompId()} starts, from the message's start.
     */
    public static final int ON_BEHALF_OF_COMP_ID_OFFSET = 59;

    /**
     * Where {@link #onBehalfOfSubId()} starts, from the message's start.
     */
    public static final int ON_BEHALF_OF_SUB_ID_OFFSET = 100;

    /**
     * Where {@link #onBehalfOfLocationId()} starts, from the message's start.
     */
    public static final int ON_BEHALF_OF_LOCATION_ID_OFFSET = 141;

    private final TextView originatorUserIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView clearingAccountOptionalView = new TextView(14, (byte) '\u0000', false, true);

    private final TextView onBehalfOfCompIdView = new TextView(41, (byte) '\u0000', false, true);

    private final TextView onBehalfOfSubIdView = new TextView(41, (byte) '\u0000', false, true);

    private final TextView onBehalfOfLocationIdView = new TextView(41, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteRequestMessage() {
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
     * orderQty
     *
     * @return the raw integer, the value times ten to the power of ORDER_QTY_OPTIONAL_DECIMALS
     */
    public long orderQtyOptional() {
        return Codec.getLongLE(buffer, offset + ORDER_QTY_OPTIONAL_OFFSET);
    }

    /**
     * rfqReqID
     *
     * @return the value
     */
    public long rfqReqId() {
        return Codec.getLongLE(buffer, offset + RFQ_REQ_ID_OFFSET);
    }

    /**
     * symbol
     *
     * @return the value
     */
    public int symbol() {
        return Codec.getIntLE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * clearingFirm
     *
     * @return the value
     */
    public int clearingFirmOptional() {
        return Codec.getIntLE(buffer, offset + CLEARING_FIRM_OPTIONAL_OFFSET);
    }

    /**
     * clearingAccount
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingAccountOptional() {
        return clearingAccountOptionalView.wrap(buffer, offset + CLEARING_ACCOUNT_OPTIONAL_OFFSET);
    }

    /**
     * onBehalfOfCompId
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView onBehalfOfCompId() {
        return onBehalfOfCompIdView.wrap(buffer, offset + ON_BEHALF_OF_COMP_ID_OFFSET);
    }

    /**
     * onBehalfOfSubID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView onBehalfOfSubId() {
        return onBehalfOfSubIdView.wrap(buffer, offset + ON_BEHALF_OF_SUB_ID_OFFSET);
    }

    /**
     * onBehalfOfLocationID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView onBehalfOfLocationId() {
        return onBehalfOfLocationIdView.wrap(buffer, offset + ON_BEHALF_OF_LOCATION_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("originatorUserId=").append(originatorUserId());
        SideOptional sideOptional = sideOptional();
        if (sideOptional == null) {
            builder.append(", sideOptional=").append(sideOptionalRaw());
        }
        else {
            builder.append(", sideOptional=").append(sideOptional.name());
        }
        builder.append(", orderQtyOptional=").append(orderQtyOptional());
        builder.append(", rfqReqId=").append(rfqReqId());
        builder.append(", symbol=").append(symbol());
        builder.append(", clearingFirmOptional=").append(clearingFirmOptional());
        builder.append(", clearingAccountOptional=").append(clearingAccountOptional());
        builder.append(", onBehalfOfCompId=").append(onBehalfOfCompId());
        builder.append(", onBehalfOfSubId=").append(onBehalfOfSubId());
        builder.append(", onBehalfOfLocationId=").append(onBehalfOfLocationId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}

package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_35.messages.application;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_35.enums.ActionType;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_35.enums.Emm;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_35.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_35.types.Flyweight;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_35.types.Message;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_35.types.TextView;

/**
 * Represents the DeclarationCancelAndRefusalMessage message from the OrderEntryGateway protocol.
 *
 * <p>
 * DeclarationCancelAndRefusalMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DeclarationCancelAndRefusalMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Declaration Cancel And Refusal Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 58;

    /**
     * Where {@link #clMsgSeqNum()} starts, from the message's start.
     */
    public static final int CL_MSG_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 4;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 12;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 20;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 28;

    /**
     * Where {@link #emm()} starts, from the message's start.
     */
    public static final int EMM_OFFSET = 32;

    /**
     * Where {@link #declarationId()} starts, from the message's start.
     */
    public static final int DECLARATION_ID_OFFSET = 33;

    /**
     * Where {@link #actionType()} starts, from the message's start.
     */
    public static final int ACTION_TYPE_OFFSET = 41;

    /**
     * Where {@link #tradeUniqueIdentifier()} starts, from the message's start.
     */
    public static final int TRADE_UNIQUE_IDENTIFIER_OFFSET = 42;

    private final TextView firmIdView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView tradeUniqueIdentifierView = new TextView(16, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DeclarationCancelAndRefusalMessage() {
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
     * clMsgSeqNum
     *
     * @return the value
     */
    public long clMsgSeqNum() {
        return Codec.getIntLE(buffer, offset + CL_MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * firmID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firmId() {
        return firmIdView.wrap(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * firmID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long firmIdRaw() {
        return Codec.getLongBE(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * sendingTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * clientOrderID
     *
     * @return the value
     */
    public long clientOrderId() {
        return Codec.getLongLE(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * symbolIndex
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * eMM
     *
     * @return the value, or null when the protocol declares none for {@link #emmRaw()}
     */
    public Emm emm() {
        return Emm.get(emmRaw());
    }

    /**
     * eMM
     *
     * @return the value as it was sent
     */
    public short emmRaw() {
        return (short) (buffer.getByte(offset + EMM_OFFSET) & 0xFF);
    }

    /**
     * declarationID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long declarationId() {
        return Codec.getLongLE(buffer, offset + DECLARATION_ID_OFFSET);
    }

    /**
     * actionType
     *
     * @return the value, or null when the protocol declares none for {@link #actionTypeRaw()}
     */
    public ActionType actionType() {
        return ActionType.get(actionTypeRaw());
    }

    /**
     * actionType
     *
     * @return the value as it was sent
     */
    public short actionTypeRaw() {
        return (short) (buffer.getByte(offset + ACTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * tradeUniqueIdentifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradeUniqueIdentifier() {
        return tradeUniqueIdentifierView.wrap(buffer, offset + TRADE_UNIQUE_IDENTIFIER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clMsgSeqNum=").append(clMsgSeqNum());
        builder.append(", firmId=").append(firmId());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", clientOrderId=").append(clientOrderId());
        builder.append(", symbolIndex=").append(symbolIndex());
        Emm emm = emm();
        if (emm == null) {
            builder.append(", emm=").append(emmRaw());
        }
        else {
            builder.append(", emm=").append(emm.name());
        }
        builder.append(", declarationId=").append(Long.toUnsignedString(declarationId()));
        ActionType actionType = actionType();
        if (actionType == null) {
            builder.append(", actionType=").append(actionTypeRaw());
        }
        else {
            builder.append(", actionType=").append(actionType.name());
        }
        builder.append(", tradeUniqueIdentifier=").append(tradeUniqueIdentifier());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}

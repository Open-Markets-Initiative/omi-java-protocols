package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_64.messages.application;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_64.enums.Emm;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_64.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_64.types.Flyweight;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_64.types.Message;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_64.types.TextView;

/**
 * Represents the TradeBustNotificationMessage message from the OrderEntryGateway protocol.
 *
 * <p>
 * TradeBustNotificationMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeBustNotificationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Bust Notification Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 113;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 4;

    /**
     * Where {@link #bookIn()} starts, from the message's start.
     */
    public static final int BOOK_IN_OFFSET = 12;

    /**
     * Where {@link #bookOutTimeOptional()} starts, from the message's start.
     */
    public static final int BOOK_OUT_TIME_OPTIONAL_OFFSET = 20;

    /**
     * Where {@link #oegInFromMeOptional()} starts, from the message's start.
     */
    public static final int OEG_IN_FROM_ME_OPTIONAL_OFFSET = 28;

    /**
     * Where {@link #oegOutToMemberOptional()} starts, from the message's start.
     */
    public static final int OEG_OUT_TO_MEMBER_OPTIONAL_OFFSET = 36;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 44;

    /**
     * Where {@link #emm()} starts, from the message's start.
     */
    public static final int EMM_OFFSET = 48;

    /**
     * Where {@link #executionId()} starts, from the message's start.
     */
    public static final int EXECUTION_ID_OFFSET = 49;

    /**
     * Where {@link #lastTradedPx()} starts, from the message's start.
     */
    public static final int LAST_TRADED_PX_OFFSET = 53;

    /**
     * Where {@link #lastShares()} starts, from the message's start.
     */
    public static final int LAST_SHARES_OFFSET = 61;

    /**
     * Where {@link #lisTransactionId()} starts, from the message's start.
     */
    public static final int LIS_TRANSACTION_ID_OFFSET = 69;

    /**
     * Where {@link #parentExecId()} starts, from the message's start.
     */
    public static final int PARENT_EXEC_ID_OFFSET = 73;

    /**
     * Where {@link #parentSymbolIndex()} starts, from the message's start.
     */
    public static final int PARENT_SYMBOL_INDEX_OFFSET = 77;

    /**
     * Where {@link #tradeUniqueIdentifier()} starts, from the message's start.
     */
    public static final int TRADE_UNIQUE_IDENTIFIER_OFFSET = 81;

    /**
     * Where {@link #parentTradeUniqueIdentifier()} starts, from the message's start.
     */
    public static final int PARENT_TRADE_UNIQUE_IDENTIFIER_OFFSET = 97;

    private final TextView firmIdView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView tradeUniqueIdentifierView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView parentTradeUniqueIdentifierView = new TextView(16, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeBustNotificationMessage() {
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
     * msgSeqNum
     *
     * @return the value
     */
    public long msgSeqNum() {
        return Codec.getIntLE(buffer, offset + MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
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
     * bookIn
     *
     * @return nanoseconds since the Unix epoch
     */
    public long bookIn() {
        return Codec.getLongLE(buffer, offset + BOOK_IN_OFFSET);
    }

    /**
     * bookOUTTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long bookOutTimeOptional() {
        return Codec.getLongLE(buffer, offset + BOOK_OUT_TIME_OPTIONAL_OFFSET);
    }

    /**
     * oEGINFromME
     *
     * @return nanoseconds since the Unix epoch
     */
    public long oegInFromMeOptional() {
        return Codec.getLongLE(buffer, offset + OEG_IN_FROM_ME_OPTIONAL_OFFSET);
    }

    /**
     * oEGOUTToMember
     *
     * @return nanoseconds since the Unix epoch
     */
    public long oegOutToMemberOptional() {
        return Codec.getLongLE(buffer, offset + OEG_OUT_TO_MEMBER_OPTIONAL_OFFSET);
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
     * executionID
     *
     * @return the value
     */
    public long executionId() {
        return Codec.getIntLE(buffer, offset + EXECUTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * lastTradedPx
     *
     * @return the value
     */
    public long lastTradedPx() {
        return Codec.getLongLE(buffer, offset + LAST_TRADED_PX_OFFSET);
    }

    /**
     * lastShares
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long lastShares() {
        return Codec.getLongLE(buffer, offset + LAST_SHARES_OFFSET);
    }

    /**
     * lISTransactionID
     *
     * @return the value
     */
    public long lisTransactionId() {
        return Codec.getIntLE(buffer, offset + LIS_TRANSACTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * parentExecID
     *
     * @return the value
     */
    public long parentExecId() {
        return Codec.getIntLE(buffer, offset + PARENT_EXEC_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * parentSymbolIndex
     *
     * @return the value
     */
    public long parentSymbolIndex() {
        return Codec.getIntLE(buffer, offset + PARENT_SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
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

    /**
     * parentTradeUniqueIdentifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView parentTradeUniqueIdentifier() {
        return parentTradeUniqueIdentifierView.wrap(buffer, offset + PARENT_TRADE_UNIQUE_IDENTIFIER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("msgSeqNum=").append(msgSeqNum());
        builder.append(", firmId=").append(firmId());
        builder.append(", bookIn=").append(bookIn());
        builder.append(", bookOutTimeOptional=").append(bookOutTimeOptional());
        builder.append(", oegInFromMeOptional=").append(oegInFromMeOptional());
        builder.append(", oegOutToMemberOptional=").append(oegOutToMemberOptional());
        builder.append(", symbolIndex=").append(symbolIndex());
        Emm emm = emm();
        if (emm == null) {
            builder.append(", emm=").append(emmRaw());
        }
        else {
            builder.append(", emm=").append(emm.name());
        }
        builder.append(", executionId=").append(executionId());
        builder.append(", lastTradedPx=").append(lastTradedPx());
        builder.append(", lastShares=").append(Long.toUnsignedString(lastShares()));
        builder.append(", lisTransactionId=").append(lisTransactionId());
        builder.append(", parentExecId=").append(parentExecId());
        builder.append(", parentSymbolIndex=").append(parentSymbolIndex());
        builder.append(", tradeUniqueIdentifier=").append(tradeUniqueIdentifier());
        builder.append(", parentTradeUniqueIdentifier=").append(parentTradeUniqueIdentifier());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}

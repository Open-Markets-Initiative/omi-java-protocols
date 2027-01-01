package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_67.messages.application;

import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_67.enums.AccountType;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_67.enums.DeclarationEventType;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_67.enums.DeclarationStatus;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_67.enums.Emm;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_67.enums.GuaranteeFlagOptional;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_67.enums.OperationType;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_67.enums.SessionOptional;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_67.enums.Side;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_67.enums.TradeType;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_67.types.Codec;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_67.types.Flyweight;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_67.types.Message;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_67.types.TextView;

/**
 * Represents the DcShortDeclarationFillMessage message from the DropCopyGateway protocol.
 *
 * <p>
 * DCShortDeclarationFillMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DcShortDeclarationFillMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Dc Short Declaration Fill Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 228;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #produceTime()} starts, from the message's start.
     */
    public static final int PRODUCE_TIME_OFFSET = 4;

    /**
     * Where {@link #consumeTime()} starts, from the message's start.
     */
    public static final int CONSUME_TIME_OFFSET = 12;

    /**
     * Where {@link #messageSendingTime()} starts, from the message's start.
     */
    public static final int MESSAGE_SENDING_TIME_OFFSET = 20;

    /**
     * Where {@link #bookIn()} starts, from the message's start.
     */
    public static final int BOOK_IN_OFFSET = 28;

    /**
     * Where {@link #bookOutTime()} starts, from the message's start.
     */
    public static final int BOOK_OUT_TIME_OFFSET = 36;

    /**
     * Where {@link #oeginFromMember()} starts, from the message's start.
     */
    public static final int OEGIN_FROM_MEMBER_OFFSET = 44;

    /**
     * Where {@link #oegoutTimeToMe()} starts, from the message's start.
     */
    public static final int OEGOUT_TIME_TO_ME_OFFSET = 52;

    /**
     * Where {@link #operationType()} starts, from the message's start.
     */
    public static final int OPERATION_TYPE_OFFSET = 60;

    /**
     * Where {@link #declarationEventType()} starts, from the message's start.
     */
    public static final int DECLARATION_EVENT_TYPE_OFFSET = 61;

    /**
     * Where {@link #declarationStatus()} starts, from the message's start.
     */
    public static final int DECLARATION_STATUS_OFFSET = 62;

    /**
     * Where {@link #eventId()} starts, from the message's start.
     */
    public static final int EVENT_ID_OFFSET = 63;

    /**
     * Where {@link #emm()} starts, from the message's start.
     */
    public static final int EMM_OFFSET = 71;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 72;

    /**
     * Where {@link #declarationId()} starts, from the message's start.
     */
    public static final int DECLARATION_ID_OFFSET = 76;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 84;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 92;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 100;

    /**
     * Where {@link #crossOrderIndicator()} starts, from the message's start.
     */
    public static final int CROSS_ORDER_INDICATOR_OFFSET = 101;

    /**
     * Where {@link #tradeTime()} starts, from the message's start.
     */
    public static final int TRADE_TIME_OFFSET = 102;

    /**
     * Where {@link #enteringCounterparty()} starts, from the message's start.
     */
    public static final int ENTERING_COUNTERPARTY_OFFSET = 110;

    /**
     * Where {@link #sessionOptional()} starts, from the message's start.
     */
    public static final int SESSION_OPTIONAL_OFFSET = 118;

    /**
     * Where {@link #tradeType()} starts, from the message's start.
     */
    public static final int TRADE_TYPE_OFFSET = 119;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 120;

    /**
     * Where {@link #oePartitionId()} starts, from the message's start.
     */
    public static final int OE_PARTITION_ID_OFFSET = 128;

    /**
     * Where {@link #logicalAccessId()} starts, from the message's start.
     */
    public static final int LOGICAL_ACCESS_ID_OFFSET = 130;

    /**
     * Where {@link #traderId()} starts, from the message's start.
     */
    public static final int TRADER_ID_OFFSET = 134;

    /**
     * Where {@link #investorId()} starts, from the message's start.
     */
    public static final int INVESTOR_ID_OFFSET = 150;

    /**
     * Where {@link #principalCode()} starts, from the message's start.
     */
    public static final int PRINCIPAL_CODE_OFFSET = 166;

    /**
     * Where {@link #clearingFirmIdOptional()} starts, from the message's start.
     */
    public static final int CLEARING_FIRM_ID_OPTIONAL_OFFSET = 174;

    /**
     * Where {@link #clearingAccount()} starts, from the message's start.
     */
    public static final int CLEARING_ACCOUNT_OFFSET = 182;

    /**
     * Where {@link #accountType()} starts, from the message's start.
     */
    public static final int ACCOUNT_TYPE_OFFSET = 198;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 199;

    /**
     * Where {@link #freeText()} starts, from the message's start.
     */
    public static final int FREE_TEXT_OFFSET = 207;

    /**
     * Where {@link #settlementPeriodOptional()} starts, from the message's start.
     */
    public static final int SETTLEMENT_PERIOD_OPTIONAL_OFFSET = 225;

    /**
     * Where {@link #settlementFlagOptional()} starts, from the message's start.
     */
    public static final int SETTLEMENT_FLAG_OPTIONAL_OFFSET = 226;

    /**
     * Where {@link #guaranteeFlagOptional()} starts, from the message's start.
     */
    public static final int GUARANTEE_FLAG_OPTIONAL_OFFSET = 227;

    private final TextView enteringCounterpartyView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView firmIdView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView traderIdView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView investorIdView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView principalCodeView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView clearingFirmIdOptionalView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView clearingAccountView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView freeTextView = new TextView(18, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DcShortDeclarationFillMessage() {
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
     * produceTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long produceTime() {
        return Codec.getLongLE(buffer, offset + PRODUCE_TIME_OFFSET);
    }

    /**
     * consumeTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long consumeTime() {
        return Codec.getLongLE(buffer, offset + CONSUME_TIME_OFFSET);
    }

    /**
     * messageSendingTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long messageSendingTime() {
        return Codec.getLongLE(buffer, offset + MESSAGE_SENDING_TIME_OFFSET);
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
    public long bookOutTime() {
        return Codec.getLongLE(buffer, offset + BOOK_OUT_TIME_OFFSET);
    }

    /**
     * oEGINFromMember
     *
     * @return nanoseconds since the Unix epoch
     */
    public long oeginFromMember() {
        return Codec.getLongLE(buffer, offset + OEGIN_FROM_MEMBER_OFFSET);
    }

    /**
     * oEGOUTTimeToME
     *
     * @return nanoseconds since the Unix epoch
     */
    public long oegoutTimeToMe() {
        return Codec.getLongLE(buffer, offset + OEGOUT_TIME_TO_ME_OFFSET);
    }

    /**
     * operationType
     *
     * @return the value, or null when the protocol declares none for {@link #operationTypeRaw()}
     */
    public OperationType operationType() {
        return OperationType.get(operationTypeRaw());
    }

    /**
     * operationType
     *
     * @return the value as it was sent
     */
    public short operationTypeRaw() {
        return (short) (buffer.getByte(offset + OPERATION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * declarationEventType
     *
     * @return the value, or null when the protocol declares none for {@link #declarationEventTypeRaw()}
     */
    public DeclarationEventType declarationEventType() {
        return DeclarationEventType.get(declarationEventTypeRaw());
    }

    /**
     * declarationEventType
     *
     * @return the value as it was sent
     */
    public short declarationEventTypeRaw() {
        return (short) (buffer.getByte(offset + DECLARATION_EVENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * declarationStatus
     *
     * @return the value, or null when the protocol declares none for {@link #declarationStatusRaw()}
     */
    public DeclarationStatus declarationStatus() {
        return DeclarationStatus.get(declarationStatusRaw());
    }

    /**
     * declarationStatus
     *
     * @return the value as it was sent
     */
    public short declarationStatusRaw() {
        return (short) (buffer.getByte(offset + DECLARATION_STATUS_OFFSET) & 0xFF);
    }

    /**
     * eventId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long eventId() {
        return Codec.getLongLE(buffer, offset + EVENT_ID_OFFSET);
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
     * symbolIndex
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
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
     * price
     *
     * @return the value
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * quantity
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantity() {
        return Codec.getLongLE(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * side
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * crossOrderIndicator
     *
     * @return the value
     */
    public short crossOrderIndicator() {
        return (short) (buffer.getByte(offset + CROSS_ORDER_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * tradeTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long tradeTime() {
        return Codec.getLongLE(buffer, offset + TRADE_TIME_OFFSET);
    }

    /**
     * enteringCounterparty
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView enteringCounterparty() {
        return enteringCounterpartyView.wrap(buffer, offset + ENTERING_COUNTERPARTY_OFFSET);
    }

    /**
     * enteringCounterparty
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long enteringCounterpartyRaw() {
        return Codec.getLongBE(buffer, offset + ENTERING_COUNTERPARTY_OFFSET);
    }

    /**
     * session
     *
     * @return the value, or null when the protocol declares none for {@link #sessionOptionalRaw()}
     */
    public SessionOptional sessionOptional() {
        return SessionOptional.get(sessionOptionalRaw());
    }

    /**
     * session
     *
     * @return the value as it was sent
     */
    public short sessionOptionalRaw() {
        return (short) (buffer.getByte(offset + SESSION_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * tradeType
     *
     * @return the value, or null when the protocol declares none for {@link #tradeTypeRaw()}
     */
    public TradeType tradeType() {
        return TradeType.get(tradeTypeRaw());
    }

    /**
     * tradeType
     *
     * @return the value as it was sent
     */
    public short tradeTypeRaw() {
        return (short) (buffer.getByte(offset + TRADE_TYPE_OFFSET) & 0xFF);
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
     * oEPartitionID
     *
     * @return the value
     */
    public int oePartitionId() {
        return Codec.getShortLE(buffer, offset + OE_PARTITION_ID_OFFSET) & 0xFFFF;
    }

    /**
     * logicalAccessID
     *
     * @return the value
     */
    public long logicalAccessId() {
        return Codec.getIntLE(buffer, offset + LOGICAL_ACCESS_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * traderID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView traderId() {
        return traderIdView.wrap(buffer, offset + TRADER_ID_OFFSET);
    }

    /**
     * investorID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView investorId() {
        return investorIdView.wrap(buffer, offset + INVESTOR_ID_OFFSET);
    }

    /**
     * principalCode
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView principalCode() {
        return principalCodeView.wrap(buffer, offset + PRINCIPAL_CODE_OFFSET);
    }

    /**
     * principalCode
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long principalCodeRaw() {
        return Codec.getLongBE(buffer, offset + PRINCIPAL_CODE_OFFSET);
    }

    /**
     * clearingFirmID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingFirmIdOptional() {
        return clearingFirmIdOptionalView.wrap(buffer, offset + CLEARING_FIRM_ID_OPTIONAL_OFFSET);
    }

    /**
     * clearingFirmID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingFirmIdOptionalRaw() {
        return Codec.getLongBE(buffer, offset + CLEARING_FIRM_ID_OPTIONAL_OFFSET);
    }

    /**
     * clearingAccount
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingAccount() {
        return clearingAccountView.wrap(buffer, offset + CLEARING_ACCOUNT_OFFSET);
    }

    /**
     * accountType
     *
     * @return the value, or null when the protocol declares none for {@link #accountTypeRaw()}
     */
    public AccountType accountType() {
        return AccountType.get(accountTypeRaw());
    }

    /**
     * accountType
     *
     * @return the value as it was sent
     */
    public short accountTypeRaw() {
        return (short) (buffer.getByte(offset + ACCOUNT_TYPE_OFFSET) & 0xFF);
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
     * freeText
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView freeText() {
        return freeTextView.wrap(buffer, offset + FREE_TEXT_OFFSET);
    }

    /**
     * settlementPeriod
     *
     * @return the value
     */
    public short settlementPeriodOptional() {
        return (short) (buffer.getByte(offset + SETTLEMENT_PERIOD_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * settlementFlag
     *
     * @return the value
     */
    public short settlementFlagOptional() {
        return (short) (buffer.getByte(offset + SETTLEMENT_FLAG_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * guaranteeFlag
     *
     * @return the value, or null when the protocol declares none for {@link #guaranteeFlagOptionalRaw()}
     */
    public GuaranteeFlagOptional guaranteeFlagOptional() {
        return GuaranteeFlagOptional.get(guaranteeFlagOptionalRaw());
    }

    /**
     * guaranteeFlag
     *
     * @return the value as it was sent
     */
    public short guaranteeFlagOptionalRaw() {
        return (short) (buffer.getByte(offset + GUARANTEE_FLAG_OPTIONAL_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("msgSeqNum=").append(msgSeqNum());
        builder.append(", produceTime=").append(produceTime());
        builder.append(", consumeTime=").append(consumeTime());
        builder.append(", messageSendingTime=").append(messageSendingTime());
        builder.append(", bookIn=").append(bookIn());
        builder.append(", bookOutTime=").append(bookOutTime());
        builder.append(", oeginFromMember=").append(oeginFromMember());
        builder.append(", oegoutTimeToMe=").append(oegoutTimeToMe());
        OperationType operationType = operationType();
        if (operationType == null) {
            builder.append(", operationType=").append(operationTypeRaw());
        }
        else {
            builder.append(", operationType=").append(operationType.name());
        }
        DeclarationEventType declarationEventType = declarationEventType();
        if (declarationEventType == null) {
            builder.append(", declarationEventType=").append(declarationEventTypeRaw());
        }
        else {
            builder.append(", declarationEventType=").append(declarationEventType.name());
        }
        DeclarationStatus declarationStatus = declarationStatus();
        if (declarationStatus == null) {
            builder.append(", declarationStatus=").append(declarationStatusRaw());
        }
        else {
            builder.append(", declarationStatus=").append(declarationStatus.name());
        }
        builder.append(", eventId=").append(Long.toUnsignedString(eventId()));
        Emm emm = emm();
        if (emm == null) {
            builder.append(", emm=").append(emmRaw());
        }
        else {
            builder.append(", emm=").append(emm.name());
        }
        builder.append(", symbolIndex=").append(symbolIndex());
        builder.append(", declarationId=").append(Long.toUnsignedString(declarationId()));
        builder.append(", price=").append(price());
        builder.append(", quantity=").append(Long.toUnsignedString(quantity()));
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", crossOrderIndicator=").append(crossOrderIndicator());
        builder.append(", tradeTime=").append(tradeTime());
        builder.append(", enteringCounterparty=").append(enteringCounterparty());
        SessionOptional sessionOptional = sessionOptional();
        if (sessionOptional == null) {
            builder.append(", sessionOptional=").append(sessionOptionalRaw());
        }
        else {
            builder.append(", sessionOptional=").append(sessionOptional.name());
        }
        TradeType tradeType = tradeType();
        if (tradeType == null) {
            builder.append(", tradeType=").append(tradeTypeRaw());
        }
        else {
            builder.append(", tradeType=").append(tradeType.name());
        }
        builder.append(", firmId=").append(firmId());
        builder.append(", oePartitionId=").append(oePartitionId());
        builder.append(", logicalAccessId=").append(logicalAccessId());
        builder.append(", traderId=").append(traderId());
        builder.append(", investorId=").append(investorId());
        builder.append(", principalCode=").append(principalCode());
        builder.append(", clearingFirmIdOptional=").append(clearingFirmIdOptional());
        builder.append(", clearingAccount=").append(clearingAccount());
        AccountType accountType = accountType();
        if (accountType == null) {
            builder.append(", accountType=").append(accountTypeRaw());
        }
        else {
            builder.append(", accountType=").append(accountType.name());
        }
        builder.append(", clientOrderId=").append(clientOrderId());
        builder.append(", freeText=").append(freeText());
        builder.append(", settlementPeriodOptional=").append(settlementPeriodOptional());
        builder.append(", settlementFlagOptional=").append(settlementFlagOptional());
        GuaranteeFlagOptional guaranteeFlagOptional = guaranteeFlagOptional();
        if (guaranteeFlagOptional == null) {
            builder.append(", guaranteeFlagOptional=").append(guaranteeFlagOptionalRaw());
        }
        else {
            builder.append(", guaranteeFlagOptional=").append(guaranteeFlagOptional.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}

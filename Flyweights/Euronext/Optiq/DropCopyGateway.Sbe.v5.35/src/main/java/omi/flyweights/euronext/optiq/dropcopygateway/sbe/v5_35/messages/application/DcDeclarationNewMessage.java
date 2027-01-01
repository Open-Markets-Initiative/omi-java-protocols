package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_35.messages.application;

import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_35.enums.AccountType;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_35.enums.DeclarationEventType;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_35.enums.DeclarationStatus;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_35.enums.Emm;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_35.enums.GuaranteeFlag;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_35.enums.OperationType;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_35.enums.Side;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_35.enums.TransactionPriceType;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_35.types.Codec;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_35.types.Flyweight;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_35.types.Message;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_35.types.TextView;

/**
 * Represents the DcDeclarationNewMessage message from the DropCopyGateway protocol.
 *
 * <p>
 * DCDeclarationNewMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DcDeclarationNewMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Dc Declaration New Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 221;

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
     * Where {@link #eventId()} starts, from the message's start.
     */
    public static final int EVENT_ID_OFFSET = 60;

    /**
     * Where {@link #declarationEventType()} starts, from the message's start.
     */
    public static final int DECLARATION_EVENT_TYPE_OFFSET = 68;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 69;

    /**
     * Where {@link #oeSessionId()} starts, from the message's start.
     */
    public static final int OE_SESSION_ID_OFFSET = 77;

    /**
     * Where {@link #accountType()} starts, from the message's start.
     */
    public static final int ACCOUNT_TYPE_OFFSET = 85;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 86;

    /**
     * Where {@link #emm()} starts, from the message's start.
     */
    public static final int EMM_OFFSET = 94;

    /**
     * Where {@link #declarationId()} starts, from the message's start.
     */
    public static final int DECLARATION_ID_OFFSET = 95;

    /**
     * Where {@link #declarationStatus()} starts, from the message's start.
     */
    public static final int DECLARATION_STATUS_OFFSET = 103;

    /**
     * Where {@link #priceOptional()} starts, from the message's start.
     */
    public static final int PRICE_OPTIONAL_OFFSET = 104;

    /**
     * Where {@link #quantityOptional()} starts, from the message's start.
     */
    public static final int QUANTITY_OPTIONAL_OFFSET = 112;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 120;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 121;

    /**
     * Where {@link #operationType()} starts, from the message's start.
     */
    public static final int OPERATION_TYPE_OFFSET = 125;

    /**
     * Where {@link #crossOrderIndicator()} starts, from the message's start.
     */
    public static final int CROSS_ORDER_INDICATOR_OFFSET = 126;

    /**
     * Where {@link #enteringCounterparty()} starts, from the message's start.
     */
    public static final int ENTERING_COUNTERPARTY_OFFSET = 127;

    /**
     * Where {@link #traderId()} starts, from the message's start.
     */
    public static final int TRADER_ID_OFFSET = 135;

    /**
     * Where {@link #investorId()} starts, from the message's start.
     */
    public static final int INVESTOR_ID_OFFSET = 151;

    /**
     * Where {@link #freeText()} starts, from the message's start.
     */
    public static final int FREE_TEXT_OFFSET = 167;

    /**
     * Where {@link #principalCode()} starts, from the message's start.
     */
    public static final int PRINCIPAL_CODE_OFFSET = 185;

    /**
     * Where {@link #clearingFirmIdOptional()} starts, from the message's start.
     */
    public static final int CLEARING_FIRM_ID_OPTIONAL_OFFSET = 193;

    /**
     * Where {@link #clearingAccount()} starts, from the message's start.
     */
    public static final int CLEARING_ACCOUNT_OFFSET = 201;

    /**
     * Where {@link #settlementPeriod()} starts, from the message's start.
     */
    public static final int SETTLEMENT_PERIOD_OFFSET = 217;

    /**
     * Where {@link #settlementFlag()} starts, from the message's start.
     */
    public static final int SETTLEMENT_FLAG_OFFSET = 218;

    /**
     * Where {@link #guaranteeFlag()} starts, from the message's start.
     */
    public static final int GUARANTEE_FLAG_OFFSET = 219;

    /**
     * Where {@link #transactionPriceType()} starts, from the message's start.
     */
    public static final int TRANSACTION_PRICE_TYPE_OFFSET = 220;

    private final TextView firmIdView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView enteringCounterpartyView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView traderIdView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView investorIdView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView freeTextView = new TextView(18, (byte) '\u0000', false, true);

    private final TextView principalCodeView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView clearingFirmIdOptionalView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView clearingAccountView = new TextView(16, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DcDeclarationNewMessage() {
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
     * eventId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long eventId() {
        return Codec.getLongLE(buffer, offset + EVENT_ID_OFFSET);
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
     * oESessionID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long oeSessionId() {
        return Codec.getLongLE(buffer, offset + OE_SESSION_ID_OFFSET);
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
     * price
     *
     * @return the value
     */
    public long priceOptional() {
        return Codec.getLongLE(buffer, offset + PRICE_OPTIONAL_OFFSET);
    }

    /**
     * quantity
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantityOptional() {
        return Codec.getLongLE(buffer, offset + QUANTITY_OPTIONAL_OFFSET);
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
     * symbolIndex
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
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
     * crossOrderIndicator
     *
     * @return the value
     */
    public short crossOrderIndicator() {
        return (short) (buffer.getByte(offset + CROSS_ORDER_INDICATOR_OFFSET) & 0xFF);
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
     * settlementPeriod
     *
     * @return the value
     */
    public short settlementPeriod() {
        return (short) (buffer.getByte(offset + SETTLEMENT_PERIOD_OFFSET) & 0xFF);
    }

    /**
     * settlementFlag
     *
     * @return the value
     */
    public short settlementFlag() {
        return (short) (buffer.getByte(offset + SETTLEMENT_FLAG_OFFSET) & 0xFF);
    }

    /**
     * guaranteeFlag
     *
     * @return the value, or null when the protocol declares none for {@link #guaranteeFlagRaw()}
     */
    public GuaranteeFlag guaranteeFlag() {
        return GuaranteeFlag.get(guaranteeFlagRaw());
    }

    /**
     * guaranteeFlag
     *
     * @return the value as it was sent
     */
    public short guaranteeFlagRaw() {
        return (short) (buffer.getByte(offset + GUARANTEE_FLAG_OFFSET) & 0xFF);
    }

    /**
     * transactionPriceType
     *
     * @return the value, or null when the protocol declares none for {@link #transactionPriceTypeRaw()}
     */
    public TransactionPriceType transactionPriceType() {
        return TransactionPriceType.get(transactionPriceTypeRaw());
    }

    /**
     * transactionPriceType
     *
     * @return the value as it was sent
     */
    public short transactionPriceTypeRaw() {
        return (short) (buffer.getByte(offset + TRANSACTION_PRICE_TYPE_OFFSET) & 0xFF);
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
        builder.append(", eventId=").append(Long.toUnsignedString(eventId()));
        DeclarationEventType declarationEventType = declarationEventType();
        if (declarationEventType == null) {
            builder.append(", declarationEventType=").append(declarationEventTypeRaw());
        }
        else {
            builder.append(", declarationEventType=").append(declarationEventType.name());
        }
        builder.append(", firmId=").append(firmId());
        builder.append(", oeSessionId=").append(Long.toUnsignedString(oeSessionId()));
        AccountType accountType = accountType();
        if (accountType == null) {
            builder.append(", accountType=").append(accountTypeRaw());
        }
        else {
            builder.append(", accountType=").append(accountType.name());
        }
        builder.append(", clientOrderId=").append(clientOrderId());
        Emm emm = emm();
        if (emm == null) {
            builder.append(", emm=").append(emmRaw());
        }
        else {
            builder.append(", emm=").append(emm.name());
        }
        builder.append(", declarationId=").append(Long.toUnsignedString(declarationId()));
        DeclarationStatus declarationStatus = declarationStatus();
        if (declarationStatus == null) {
            builder.append(", declarationStatus=").append(declarationStatusRaw());
        }
        else {
            builder.append(", declarationStatus=").append(declarationStatus.name());
        }
        builder.append(", priceOptional=").append(priceOptional());
        builder.append(", quantityOptional=").append(Long.toUnsignedString(quantityOptional()));
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", symbolIndex=").append(symbolIndex());
        OperationType operationType = operationType();
        if (operationType == null) {
            builder.append(", operationType=").append(operationTypeRaw());
        }
        else {
            builder.append(", operationType=").append(operationType.name());
        }
        builder.append(", crossOrderIndicator=").append(crossOrderIndicator());
        builder.append(", enteringCounterparty=").append(enteringCounterparty());
        builder.append(", traderId=").append(traderId());
        builder.append(", investorId=").append(investorId());
        builder.append(", freeText=").append(freeText());
        builder.append(", principalCode=").append(principalCode());
        builder.append(", clearingFirmIdOptional=").append(clearingFirmIdOptional());
        builder.append(", clearingAccount=").append(clearingAccount());
        builder.append(", settlementPeriod=").append(settlementPeriod());
        builder.append(", settlementFlag=").append(settlementFlag());
        GuaranteeFlag guaranteeFlag = guaranteeFlag();
        if (guaranteeFlag == null) {
            builder.append(", guaranteeFlag=").append(guaranteeFlagRaw());
        }
        else {
            builder.append(", guaranteeFlag=").append(guaranteeFlag.name());
        }
        TransactionPriceType transactionPriceType = transactionPriceType();
        if (transactionPriceType == null) {
            builder.append(", transactionPriceType=").append(transactionPriceTypeRaw());
        }
        else {
            builder.append(", transactionPriceType=").append(transactionPriceType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}

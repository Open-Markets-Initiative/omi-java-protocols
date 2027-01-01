package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.groups;

import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.enums.AccountType;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.enums.OperationType;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.enums.Side;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.types.Codec;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.types.Flyweight;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Short Trade Declarations Group.
 *
 * <p>
 * ShortTradeDeclarations
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class ShortTradeDeclarationsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 139;

    /**
     * Where {@link #declarationId()} starts, from the entry's start.
     */
    public static final int DECLARATION_ID_OFFSET = 0;

    /**
     * Where {@link #priceOptional()} starts, from the entry's start.
     */
    public static final int PRICE_OPTIONAL_OFFSET = 8;

    /**
     * Where {@link #quantityOptional()} starts, from the entry's start.
     */
    public static final int QUANTITY_OPTIONAL_OFFSET = 16;

    /**
     * Where {@link #operationType()} starts, from the entry's start.
     */
    public static final int OPERATION_TYPE_OFFSET = 24;

    /**
     * Where {@link #side()} starts, from the entry's start.
     */
    public static final int SIDE_OFFSET = 25;

    /**
     * Where {@link #firmId()} starts, from the entry's start.
     */
    public static final int FIRM_ID_OFFSET = 26;

    /**
     * Where {@link #oePartitionId()} starts, from the entry's start.
     */
    public static final int OE_PARTITION_ID_OFFSET = 34;

    /**
     * Where {@link #logicalAccessId()} starts, from the entry's start.
     */
    public static final int LOGICAL_ACCESS_ID_OFFSET = 36;

    /**
     * Where {@link #bookIn()} starts, from the entry's start.
     */
    public static final int BOOK_IN_OFFSET = 40;

    /**
     * Where {@link #traderId()} starts, from the entry's start.
     */
    public static final int TRADER_ID_OFFSET = 48;

    /**
     * Where {@link #investorId()} starts, from the entry's start.
     */
    public static final int INVESTOR_ID_OFFSET = 64;

    /**
     * Where {@link #principalCode()} starts, from the entry's start.
     */
    public static final int PRINCIPAL_CODE_OFFSET = 80;

    /**
     * Where {@link #clearingFirmIdOptional()} starts, from the entry's start.
     */
    public static final int CLEARING_FIRM_ID_OPTIONAL_OFFSET = 88;

    /**
     * Where {@link #clearingAccount()} starts, from the entry's start.
     */
    public static final int CLEARING_ACCOUNT_OFFSET = 96;

    /**
     * Where {@link #accountType()} starts, from the entry's start.
     */
    public static final int ACCOUNT_TYPE_OFFSET = 112;

    /**
     * Where {@link #clientOrderId()} starts, from the entry's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 113;

    /**
     * Where {@link #freeText()} starts, from the entry's start.
     */
    public static final int FREE_TEXT_OFFSET = 121;

    private final TextView firmIdView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView traderIdView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView investorIdView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView principalCodeView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView clearingFirmIdOptionalView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView clearingAccountView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView freeTextView = new TextView(18, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public ShortTradeDeclarationsGroupEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Points the entry at the bytes its list holds, before the list steps it from entry to entry.
     *
     * @param buffer the bytes holding the entries
     */
    void attach(DirectBuffer buffer) {
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
    }

    /**
     * Points the entry at the next one its list walks, in the bytes {@link #attach} gave it, without the checks of
     * {@link #wrap(DirectBuffer, int, int)}: the list checked that every entry lies inside the bytes when it was wrapped.
     *
     * @param offset where the entry starts
     */
    void step(int offset) {
        this.offset = offset;
        this.end = offset + BYTE_LENGTH;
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
     * bookIn
     *
     * @return nanoseconds since the Unix epoch
     */
    public long bookIn() {
        return Codec.getLongLE(buffer, offset + BOOK_IN_OFFSET);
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
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("declarationId=").append(Long.toUnsignedString(declarationId()));
        builder.append(", priceOptional=").append(priceOptional());
        builder.append(", quantityOptional=").append(Long.toUnsignedString(quantityOptional()));
        OperationType operationType = operationType();
        if (operationType == null) {
            builder.append(", operationType=").append(operationTypeRaw());
        }
        else {
            builder.append(", operationType=").append(operationType.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", firmId=").append(firmId());
        builder.append(", oePartitionId=").append(oePartitionId());
        builder.append(", logicalAccessId=").append(logicalAccessId());
        builder.append(", bookIn=").append(bookIn());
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
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}

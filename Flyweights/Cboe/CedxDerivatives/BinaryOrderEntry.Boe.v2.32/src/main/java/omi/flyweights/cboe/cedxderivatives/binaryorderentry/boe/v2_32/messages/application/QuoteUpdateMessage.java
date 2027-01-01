package omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.messages.application;

import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.AccountType;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.AlgorithmicIndicator;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.Capacity;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.ClientId;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.CustOrderHandlingInst;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.LiquidityProvision;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.OrderOrigination;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.PostingInstruction;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.groups.QuoteEntry;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.groups.QuoteList;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.types.Codec;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.types.Flyweight;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.types.Message;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.types.TextView;

/**
 * Represents the QuoteUpdateMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Quote Update Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteUpdateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Update Message";

    /**
     * The least length of the message in bytes, with no Quote entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 65;

    /**
     * Where {@link #quoteUpdateId()} starts, from the message's start.
     */
    public static final int QUOTE_UPDATE_ID_OFFSET = 0;

    /**
     * Where {@link #clearingFirm()} starts, from the message's start.
     */
    public static final int CLEARING_FIRM_OFFSET = 16;

    /**
     * Where {@link #clearingAccount()} starts, from the message's start.
     */
    public static final int CLEARING_ACCOUNT_OFFSET = 20;

    /**
     * Where {@link #orderOrigination()} starts, from the message's start.
     */
    public static final int ORDER_ORIGINATION_OFFSET = 24;

    /**
     * Where {@link #algorithmicIndicator()} starts, from the message's start.
     */
    public static final int ALGORITHMIC_INDICATOR_OFFSET = 25;

    /**
     * Where {@link #liquidityProvision()} starts, from the message's start.
     */
    public static final int LIQUIDITY_PROVISION_OFFSET = 26;

    /**
     * Where {@link #custOrderHandlingInst()} starts, from the message's start.
     */
    public static final int CUST_ORDER_HANDLING_INST_OFFSET = 27;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 28;

    /**
     * Where {@link #customGroupId()} starts, from the message's start.
     */
    public static final int CUSTOM_GROUP_ID_OFFSET = 44;

    /**
     * Where {@link #capacity()} starts, from the message's start.
     */
    public static final int CAPACITY_OFFSET = 46;

    /**
     * Where {@link #clientId()} starts, from the message's start.
     */
    public static final int CLIENT_ID_OFFSET = 47;

    /**
     * Where {@link #clientQualifiedRole()} starts, from the message's start.
     */
    public static final int CLIENT_QUALIFIED_ROLE_OFFSET = 51;

    /**
     * Where {@link #executorId()} starts, from the message's start.
     */
    public static final int EXECUTOR_ID_OFFSET = 52;

    /**
     * Where {@link #executorQualifiedRole()} starts, from the message's start.
     */
    public static final int EXECUTOR_QUALIFIED_ROLE_OFFSET = 56;

    /**
     * Where {@link #investorId()} starts, from the message's start.
     */
    public static final int INVESTOR_ID_OFFSET = 57;

    /**
     * Where {@link #investorQualifiedRole()} starts, from the message's start.
     */
    public static final int INVESTOR_QUALIFIED_ROLE_OFFSET = 61;

    /**
     * Where {@link #accountType()} starts, from the message's start.
     */
    public static final int ACCOUNT_TYPE_OFFSET = 62;

    /**
     * Where {@link #postingInstruction()} starts, from the message's start.
     */
    public static final int POSTING_INSTRUCTION_OFFSET = 63;

    /**
     * Where {@link #quoteCnt()} starts, from the message's start.
     */
    public static final int QUOTE_CNT_OFFSET = 64;

    /**
     * Where {@link #quote()} starts, from the message's start.
     */
    public static final int QUOTE_OFFSET = 65;

    private final TextView quoteUpdateIdView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingAccountView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView accountView = new TextView(16, (byte) '\u0000', false, true);

    private final QuoteList quoteList = new QuoteList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteUpdateMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Quote entries as {@link #quoteCnt()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = QUOTE_OFFSET + (long) quoteCnt() * QuoteEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * ID chosen by the client. Characters in the ASCII range 33–126 are allowed, except for comma, semicolon, and pipe, the ’at’ symbol and double quotes. Responses, both to the Quote Update and any Quote Executions, Quote Cancellations, and Quote Modification messages will include this identifier. Note: Cboe only enforces uniqueness of QuoteUpdateID values among those not yet acknowledged by the matching en- gine. However, we strongly recommend that you keep your QuoteUpdateID values day- unique.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quoteUpdateId() {
        return quoteUpdateIdView.wrap(buffer, offset + QUOTE_UPDATE_ID_OFFSET);
    }

    /**
     * Clearing Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingFirm() {
        return clearingFirmView.wrap(buffer, offset + CLEARING_FIRM_OFFSET);
    }

    /**
     * Clearing Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingFirmRaw() {
        return (Codec.getIntBE(buffer, offset + CLEARING_FIRM_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Clearing Account
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingAccount() {
        return clearingAccountView.wrap(buffer, offset + CLEARING_ACCOUNT_OFFSET);
    }

    /**
     * Clearing Account
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingAccountRaw() {
        return (Codec.getIntBE(buffer, offset + CLEARING_ACCOUNT_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Order Origination
     *
     * @return the value, or null when the protocol declares none for {@link #orderOriginationRaw()}
     */
    public OrderOrigination orderOrigination() {
        return OrderOrigination.get(orderOriginationRaw());
    }

    /**
     * Order Origination
     *
     * @return the value as it was sent
     */
    public char orderOriginationRaw() {
        return (char) (buffer.getByte(offset + ORDER_ORIGINATION_OFFSET) & 0xFF);
    }

    /**
     * Algorithmic Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #algorithmicIndicatorRaw()}
     */
    public AlgorithmicIndicator algorithmicIndicator() {
        return AlgorithmicIndicator.get(algorithmicIndicatorRaw());
    }

    /**
     * Algorithmic Indicator
     *
     * @return the value as it was sent
     */
    public char algorithmicIndicatorRaw() {
        return (char) (buffer.getByte(offset + ALGORITHMIC_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Liquidity Provision
     *
     * @return the value, or null when the protocol declares none for {@link #liquidityProvisionRaw()}
     */
    public LiquidityProvision liquidityProvision() {
        return LiquidityProvision.get(liquidityProvisionRaw());
    }

    /**
     * Liquidity Provision
     *
     * @return the value as it was sent
     */
    public char liquidityProvisionRaw() {
        return (char) (buffer.getByte(offset + LIQUIDITY_PROVISION_OFFSET) & 0xFF);
    }

    /**
     * Cust Order Handling Inst
     *
     * @return the value, or null when the protocol declares none for {@link #custOrderHandlingInstRaw()}
     */
    public CustOrderHandlingInst custOrderHandlingInst() {
        return CustOrderHandlingInst.get(custOrderHandlingInstRaw());
    }

    /**
     * Cust Order Handling Inst
     *
     * @return the value as it was sent
     */
    public char custOrderHandlingInstRaw() {
        return (char) (buffer.getByte(offset + CUST_ORDER_HANDLING_INST_OFFSET) & 0xFF);
    }

    /**
     * Account
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView account() {
        return accountView.wrap(buffer, offset + ACCOUNT_OFFSET);
    }

    /**
     * Custom Group Id
     *
     * @return the value
     */
    public int customGroupId() {
        return Codec.getShortLE(buffer, offset + CUSTOM_GROUP_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Capacity
     *
     * @return the value, or null when the protocol declares none for {@link #capacityRaw()}
     */
    public Capacity capacity() {
        return Capacity.get(capacityRaw());
    }

    /**
     * Capacity
     *
     * @return the value as it was sent
     */
    public char capacityRaw() {
        return (char) (buffer.getByte(offset + CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Client Id
     *
     * @return the value, or null when the protocol declares none for {@link #clientIdRaw()}
     */
    public ClientId clientId() {
        return ClientId.get(clientIdRaw());
    }

    /**
     * Client Id
     *
     * @return the value as it was sent
     */
    public long clientIdRaw() {
        return Codec.getIntLE(buffer, offset + CLIENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Client Qualified Role
     *
     * @return the value
     */
    public short clientQualifiedRole() {
        return (short) (buffer.getByte(offset + CLIENT_QUALIFIED_ROLE_OFFSET) & 0xFF);
    }

    /**
     * Executor Id
     *
     * @return the value
     */
    public long executorId() {
        return Codec.getIntLE(buffer, offset + EXECUTOR_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Executor Qualified Role
     *
     * @return the value
     */
    public short executorQualifiedRole() {
        return (short) (buffer.getByte(offset + EXECUTOR_QUALIFIED_ROLE_OFFSET) & 0xFF);
    }

    /**
     * Investor Id
     *
     * @return the value
     */
    public long investorId() {
        return Codec.getIntLE(buffer, offset + INVESTOR_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Investor Qualified Role
     *
     * @return the value
     */
    public short investorQualifiedRole() {
        return (short) (buffer.getByte(offset + INVESTOR_QUALIFIED_ROLE_OFFSET) & 0xFF);
    }

    /**
     * Account Type
     *
     * @return the value, or null when the protocol declares none for {@link #accountTypeRaw()}
     */
    public AccountType accountType() {
        return AccountType.get(accountTypeRaw());
    }

    /**
     * Account Type
     *
     * @return the value as it was sent
     */
    public char accountTypeRaw() {
        return (char) (buffer.getByte(offset + ACCOUNT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * P = Post Only (do not remove liquidity) B = Book Only (allow removal of liquidity, avail- able for Market Makers of futures only). Note that for options, only Post Only is sup- ported.
     *
     * @return the value, or null when the protocol declares none for {@link #postingInstructionRaw()}
     */
    public PostingInstruction postingInstruction() {
        return PostingInstruction.get(postingInstructionRaw());
    }

    /**
     * P = Post Only (do not remove liquidity) B = Book Only (allow removal of liquidity, avail- able for Market Makers of futures only). Note that for options, only Post Only is sup- ported.
     *
     * @return the value as it was sent
     */
    public char postingInstructionRaw() {
        return (char) (buffer.getByte(offset + POSTING_INSTRUCTION_OFFSET) & 0xFF);
    }

    /**
     * Number of repeating groups included in this quote update. Allowed values are 1-20.
     *
     * @return the value
     */
    public short quoteCnt() {
        return (short) (buffer.getByte(offset + QUOTE_CNT_OFFSET) & 0xFF);
    }

    /**
     * Repeating group stated QuoteCnt times.
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #quoteCnt()} counts
     */
    public QuoteList quote() {
        return quoteList.wrap(buffer, offset + QUOTE_OFFSET, (int) quoteCnt());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("quoteUpdateId=").append(quoteUpdateId());
        builder.append(", clearingFirm=").append(clearingFirm());
        builder.append(", clearingAccount=").append(clearingAccount());
        OrderOrigination orderOrigination = orderOrigination();
        if (orderOrigination == null) {
            builder.append(", orderOrigination=").append(orderOriginationRaw());
        }
        else {
            builder.append(", orderOrigination=").append(orderOrigination.name());
        }
        AlgorithmicIndicator algorithmicIndicator = algorithmicIndicator();
        if (algorithmicIndicator == null) {
            builder.append(", algorithmicIndicator=").append(algorithmicIndicatorRaw());
        }
        else {
            builder.append(", algorithmicIndicator=").append(algorithmicIndicator.name());
        }
        LiquidityProvision liquidityProvision = liquidityProvision();
        if (liquidityProvision == null) {
            builder.append(", liquidityProvision=").append(liquidityProvisionRaw());
        }
        else {
            builder.append(", liquidityProvision=").append(liquidityProvision.name());
        }
        CustOrderHandlingInst custOrderHandlingInst = custOrderHandlingInst();
        if (custOrderHandlingInst == null) {
            builder.append(", custOrderHandlingInst=").append(custOrderHandlingInstRaw());
        }
        else {
            builder.append(", custOrderHandlingInst=").append(custOrderHandlingInst.name());
        }
        builder.append(", account=").append(account());
        builder.append(", customGroupId=").append(customGroupId());
        Capacity capacity = capacity();
        if (capacity == null) {
            builder.append(", capacity=").append(capacityRaw());
        }
        else {
            builder.append(", capacity=").append(capacity.name());
        }
        ClientId clientId = clientId();
        if (clientId == null) {
            builder.append(", clientId=").append(clientIdRaw());
        }
        else {
            builder.append(", clientId=").append(clientId.name());
        }
        builder.append(", clientQualifiedRole=").append(clientQualifiedRole());
        builder.append(", executorId=").append(executorId());
        builder.append(", executorQualifiedRole=").append(executorQualifiedRole());
        builder.append(", investorId=").append(investorId());
        builder.append(", investorQualifiedRole=").append(investorQualifiedRole());
        AccountType accountType = accountType();
        if (accountType == null) {
            builder.append(", accountType=").append(accountTypeRaw());
        }
        else {
            builder.append(", accountType=").append(accountType.name());
        }
        PostingInstruction postingInstruction = postingInstruction();
        if (postingInstruction == null) {
            builder.append(", postingInstruction=").append(postingInstructionRaw());
        }
        else {
            builder.append(", postingInstruction=").append(postingInstruction.name());
        }
        builder.append(", quoteCnt=").append(quoteCnt());
        builder.append(", quote=[");
        QuoteList entries = quote();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}

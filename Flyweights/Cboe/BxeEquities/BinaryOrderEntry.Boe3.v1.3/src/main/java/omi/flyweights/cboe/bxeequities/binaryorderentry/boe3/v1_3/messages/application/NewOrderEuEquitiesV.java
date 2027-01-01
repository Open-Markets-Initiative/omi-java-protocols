package omi.flyweights.cboe.bxeequities.binaryorderentry.boe3.v1_3.messages.application;

import omi.flyweights.cboe.bxeequities.binaryorderentry.boe3.v1_3.enums.AlgorithmicIndicator;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe3.v1_3.enums.Capacity;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe3.v1_3.enums.ClientQualifiedRole;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe3.v1_3.enums.DisplayIndicator;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe3.v1_3.enums.ExecInst;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe3.v1_3.enums.ExecutorQualifiedRole;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe3.v1_3.enums.ExtExecInst;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe3.v1_3.enums.InvestorQualifiedRole;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe3.v1_3.enums.LiquidityProvision;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe3.v1_3.enums.MtpModifier;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe3.v1_3.enums.OrdType;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe3.v1_3.enums.OrderOrigination;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe3.v1_3.enums.RoutingInst;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe3.v1_3.enums.Side;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe3.v1_3.enums.TimeInForce;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe3.v1_3.enums.UniqueIdLevel;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe3.v1_3.types.Codec;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe3.v1_3.types.Flyweight;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe3.v1_3.types.Message;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe3.v1_3.types.TextView;

/**
 * Represents the NewOrderEuEquitiesV message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Submits a new order; every field is fixed and must be present
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewOrderEuEquitiesV extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Order Eu Equities V";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 122;

    /**
     * Where {@link #clearingFirm()} starts, from the message's start.
     */
    public static final int CLEARING_FIRM_OFFSET = 0;

    /**
     * Where {@link #clearingAccount()} starts, from the message's start.
     */
    public static final int CLEARING_ACCOUNT_OFFSET = 4;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 8;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 28;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 36;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 44;

    /**
     * Where {@link #minQty()} starts, from the message's start.
     */
    public static final int MIN_QTY_OFFSET = 48;

    /**
     * Where {@link #maxFloor()} starts, from the message's start.
     */
    public static final int MAX_FLOOR_OFFSET = 52;

    /**
     * Where {@link #pegDifference()} starts, from the message's start.
     */
    public static final int PEG_DIFFERENCE_OFFSET = 56;

    /**
     * The decimal places of {@link #pegDifference()}: its raw integer is the value times ten to this power.
     */
    public static final int PEG_DIFFERENCE_DECIMALS = 4;

    /**
     * Where {@link #expireTime()} starts, from the message's start.
     */
    public static final int EXPIRE_TIME_OFFSET = 64;

    /**
     * Where {@link #routingInst()} starts, from the message's start.
     */
    public static final int ROUTING_INST_OFFSET = 72;

    /**
     * Where {@link #bookInst()} starts, from the message's start.
     */
    public static final int BOOK_INST_OFFSET = 74;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 76;

    /**
     * Where {@link #ordType()} starts, from the message's start.
     */
    public static final int ORD_TYPE_OFFSET = 77;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 78;

    /**
     * Where {@link #execInst()} starts, from the message's start.
     */
    public static final int EXEC_INST_OFFSET = 79;

    /**
     * Where {@link #extExecInst()} starts, from the message's start.
     */
    public static final int EXT_EXEC_INST_OFFSET = 80;

    /**
     * Where {@link #displayIndicator()} starts, from the message's start.
     */
    public static final int DISPLAY_INDICATOR_OFFSET = 81;

    /**
     * Where {@link #capacity()} starts, from the message's start.
     */
    public static final int CAPACITY_OFFSET = 82;

    /**
     * Where {@link #liquidityProvision()} starts, from the message's start.
     */
    public static final int LIQUIDITY_PROVISION_OFFSET = 83;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 84;

    /**
     * Where {@link #clientId()} starts, from the message's start.
     */
    public static final int CLIENT_ID_OFFSET = 100;

    /**
     * Where {@link #investorId()} starts, from the message's start.
     */
    public static final int INVESTOR_ID_OFFSET = 104;

    /**
     * Where {@link #executorId()} starts, from the message's start.
     */
    public static final int EXECUTOR_ID_OFFSET = 108;

    /**
     * Where {@link #riskGroupId()} starts, from the message's start.
     */
    public static final int RISK_GROUP_ID_OFFSET = 112;

    /**
     * Where {@link #clientQualifiedRole()} starts, from the message's start.
     */
    public static final int CLIENT_QUALIFIED_ROLE_OFFSET = 114;

    /**
     * Where {@link #investorQualifiedRole()} starts, from the message's start.
     */
    public static final int INVESTOR_QUALIFIED_ROLE_OFFSET = 115;

    /**
     * Where {@link #executorQualifiedRole()} starts, from the message's start.
     */
    public static final int EXECUTOR_QUALIFIED_ROLE_OFFSET = 116;

    /**
     * Where {@link #orderOrigination()} starts, from the message's start.
     */
    public static final int ORDER_ORIGINATION_OFFSET = 117;

    /**
     * Where {@link #algorithmicIndicator()} starts, from the message's start.
     */
    public static final int ALGORITHMIC_INDICATOR_OFFSET = 118;

    /**
     * Where {@link #mtpModifier()} starts, from the message's start.
     */
    public static final int MTP_MODIFIER_OFFSET = 119;

    /**
     * Where {@link #uniqueIdLevel()} starts, from the message's start.
     */
    public static final int UNIQUE_ID_LEVEL_OFFSET = 120;

    /**
     * Where {@link #tradingGroupId()} starts, from the message's start.
     */
    public static final int TRADING_GROUP_ID_OFFSET = 121;

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingAccountView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView accountView = new TextView(16, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewOrderEuEquitiesV() {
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
     * Firm that will clear the trade; if empty (all binary zero), a default is used
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingFirm() {
        return clearingFirmView.wrap(buffer, offset + CLEARING_FIRM_OFFSET);
    }

    /**
     * Firm that will clear the trade; if empty (all binary zero), a default is used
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
     * Supplemental identifier, recorded and made available in execution reports
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingAccount() {
        return clearingAccountView.wrap(buffer, offset + CLEARING_ACCOUNT_OFFSET);
    }

    /**
     * Supplemental identifier, recorded and made available in execution reports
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
     * Day-unique ID chosen by the client
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Uniform symbology identifier for the instrument
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Uniform symbology identifier for the instrument
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getLongBE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Limit price, or an optional cap price for pegged orders
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Order quantity
     *
     * @return the value
     */
    public long orderQty() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Minimum fill quantity
     *
     * @return the value
     */
    public long minQty() {
        return Codec.getIntLE(buffer, offset + MIN_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Portion of OrderQty to display; 0 displays the entire quantity
     *
     * @return the value
     */
    public long maxFloor() {
        return Codec.getIntLE(buffer, offset + MAX_FLOOR_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Signed value added to the result of the peg calculation
     *
     * @return the raw integer, the value times ten to the power of PEG_DIFFERENCE_DECIMALS
     */
    public long pegDifference() {
        return Codec.getLongLE(buffer, offset + PEG_DIFFERENCE_OFFSET);
    }

    /**
     * Date and time (in UTC) that the order expires; required for GTD orders
     *
     * @return nanoseconds since the Unix epoch
     */
    public long expireTime() {
        return Codec.getLongLE(buffer, offset + EXPIRE_TIME_OFFSET);
    }

    /**
     * Sweep chain specifying the routing strategy; each nibble is a venue in sweep priority order, the lowest being the final resting book
     *
     * @return the value, or null when the protocol declares none for {@link #routingInstRaw()}
     */
    public RoutingInst routingInst() {
        return RoutingInst.get(routingInstRaw());
    }

    /**
     * Sweep chain specifying the routing strategy; each nibble is a venue in sweep priority order, the lowest being the final resting book
     *
     * @return the value as it was sent
     */
    public int routingInstRaw() {
        return Codec.getShortLE(buffer, offset + ROUTING_INST_OFFSET) & 0xFFFF;
    }

    /**
     * Per-book behaviour options
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short bookInst() {
        return Codec.getShortLE(buffer, offset + BOOK_INST_OFFSET);
    }

    /**
     * Bit 0: reject rather than remove visible liquidity
     *
     * @return bit 0 of {@link #bookInst()}
     */
    public boolean bookInstPostOnly() {
        return (bookInst() & 1L) != 0L;
    }

    /**
     * Bits 1-3: Lit book options, unused
     *
     * @return bits 1 through 3 of {@link #bookInst()}
     */
    public int bookInstReservedBits1To() {
        return (int) ((bookInst() >>> 1) & 0x7L);
    }

    /**
     * Bits 4-7: Reserved
     *
     * @return bits 4 through 7 of {@link #bookInst()}
     */
    public int bookInstReservedBits4To() {
        return (int) ((bookInst() >>> 4) & 0xFL);
    }

    /**
     * Bit 8: a Good For Auction order left unexecuted after a Periodic Auction is re-entered as a Dark midpoint peg IOC
     *
     * @return bit 8 of {@link #bookInst()}
     */
    public boolean bookInstDarkOnExpiry() {
        return ((bookInst() >>> 8) & 1L) != 0L;
    }

    /**
     * Bit 9: the remaining quantity executes in full in an auction or not at all
     *
     * @return bit 9 of {@link #bookInst()}
     */
    public boolean bookInstAllOrNone() {
        return ((bookInst() >>> 9) & 1L) != 0L;
    }

    /**
     * Bit 10: the order cannot be cancelled while a Periodic Auction is active and it is priced at or through the indicative price
     *
     * @return bit 10 of {@link #bookInst()}
     */
    public boolean bookInstLockAuction() {
        return ((bookInst() >>> 10) & 1L) != 0L;
    }

    /**
     * Bit 11: Broker Preferencing
     *
     * @return bit 11 of {@link #bookInst()}
     */
    public boolean bookInstBrokerPreferencing() {
        return ((bookInst() >>> 11) & 1L) != 0L;
    }

    /**
     * Bits 12-15: Reserved
     *
     * @return bits 12 through 15 of {@link #bookInst()}
     */
    public int bookInstReservedBits12To() {
        return (int) ((bookInst() >>> 12) & 0xFL);
    }

    /**
     * Side of the order
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side of the order
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Order type
     *
     * @return the value, or null when the protocol declares none for {@link #ordTypeRaw()}
     */
    public OrdType ordType() {
        return OrdType.get(ordTypeRaw());
    }

    /**
     * Order type
     *
     * @return the value as it was sent
     */
    public char ordTypeRaw() {
        return (char) (buffer.getByte(offset + ORD_TYPE_OFFSET) & 0xFF);
    }

    /**
     * How long the order is in force
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * How long the order is in force
     *
     * @return the value as it was sent
     */
    public char timeInForceRaw() {
        return (char) (buffer.getByte(offset + TIME_IN_FORCE_OFFSET) & 0xFF);
    }

    /**
     * Execution instruction
     *
     * @return the value, or null when the protocol declares none for {@link #execInstRaw()}
     */
    public ExecInst execInst() {
        return ExecInst.get(execInstRaw());
    }

    /**
     * Execution instruction
     *
     * @return the value as it was sent
     */
    public char execInstRaw() {
        return (char) (buffer.getByte(offset + EXEC_INST_OFFSET) & 0xFF);
    }

    /**
     * Extended execution instruction
     *
     * @return the value, or null when the protocol declares none for {@link #extExecInstRaw()}
     */
    public ExtExecInst extExecInst() {
        return ExtExecInst.get(extExecInstRaw());
    }

    /**
     * Extended execution instruction
     *
     * @return the value as it was sent
     */
    public char extExecInstRaw() {
        return (char) (buffer.getByte(offset + EXT_EXEC_INST_OFFSET) & 0xFF);
    }

    /**
     * Whether the order is visible
     *
     * @return the value, or null when the protocol declares none for {@link #displayIndicatorRaw()}
     */
    public DisplayIndicator displayIndicator() {
        return DisplayIndicator.get(displayIndicatorRaw());
    }

    /**
     * Whether the order is visible
     *
     * @return the value as it was sent
     */
    public char displayIndicatorRaw() {
        return (char) (buffer.getByte(offset + DISPLAY_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Capacity of the order; sent on New Order only
     *
     * @return the value, or null when the protocol declares none for {@link #capacityRaw()}
     */
    public Capacity capacity() {
        return Capacity.get(capacityRaw());
    }

    /**
     * Capacity of the order; sent on New Order only
     *
     * @return the value as it was sent
     */
    public char capacityRaw() {
        return (char) (buffer.getByte(offset + CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Whether the order is related to liquidity provision activity, as defined by MiFID II
     *
     * @return the value, or null when the protocol declares none for {@link #liquidityProvisionRaw()}
     */
    public LiquidityProvision liquidityProvision() {
        return LiquidityProvision.get(liquidityProvisionRaw());
    }

    /**
     * Whether the order is related to liquidity provision activity, as defined by MiFID II
     *
     * @return the value as it was sent
     */
    public char liquidityProvisionRaw() {
        return (char) (buffer.getByte(offset + LIQUIDITY_PROVISION_OFFSET) & 0xFF);
    }

    /**
     * Account; may be made available in the clearing file
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView account() {
        return accountView.wrap(buffer, offset + ACCOUNT_OFFSET);
    }

    /**
     * Short code representing the client behind the order
     *
     * @return the value
     */
    public long clientId() {
        return Codec.getIntLE(buffer, offset + CLIENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Short code representing the investment decision maker of the order
     *
     * @return the value
     */
    public long investorId() {
        return Codec.getIntLE(buffer, offset + INVESTOR_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Short code representing the execution decision maker of the order
     *
     * @return the value
     */
    public long executorId() {
        return Codec.getIntLE(buffer, offset + EXECUTOR_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Custom risk group identifier
     *
     * @return the value
     */
    public int riskGroupId() {
        return Codec.getShortLE(buffer, offset + RISK_GROUP_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Required whenever a ClientID is specified
     *
     * @return the value, or null when the protocol declares none for {@link #clientQualifiedRoleRaw()}
     */
    public ClientQualifiedRole clientQualifiedRole() {
        return ClientQualifiedRole.get(clientQualifiedRoleRaw());
    }

    /**
     * Required whenever a ClientID is specified
     *
     * @return the value as it was sent
     */
    public short clientQualifiedRoleRaw() {
        return (short) (buffer.getByte(offset + CLIENT_QUALIFIED_ROLE_OFFSET) & 0xFF);
    }

    /**
     * Required whenever an InvestorID is specified
     *
     * @return the value, or null when the protocol declares none for {@link #investorQualifiedRoleRaw()}
     */
    public InvestorQualifiedRole investorQualifiedRole() {
        return InvestorQualifiedRole.get(investorQualifiedRoleRaw());
    }

    /**
     * Required whenever an InvestorID is specified
     *
     * @return the value as it was sent
     */
    public short investorQualifiedRoleRaw() {
        return (short) (buffer.getByte(offset + INVESTOR_QUALIFIED_ROLE_OFFSET) & 0xFF);
    }

    /**
     * Required whenever an ExecutorID is specified
     *
     * @return the value, or null when the protocol declares none for {@link #executorQualifiedRoleRaw()}
     */
    public ExecutorQualifiedRole executorQualifiedRole() {
        return ExecutorQualifiedRole.get(executorQualifiedRoleRaw());
    }

    /**
     * Required whenever an ExecutorID is specified
     *
     * @return the value as it was sent
     */
    public short executorQualifiedRoleRaw() {
        return (short) (buffer.getByte(offset + EXECUTOR_QUALIFIED_ROLE_OFFSET) & 0xFF);
    }

    /**
     * Whether DEA activity, as deemed by MiFID II, is involved in this order
     *
     * @return the value, or null when the protocol declares none for {@link #orderOriginationRaw()}
     */
    public OrderOrigination orderOrigination() {
        return OrderOrigination.get(orderOriginationRaw());
    }

    /**
     * Whether DEA activity, as deemed by MiFID II, is involved in this order
     *
     * @return the value as it was sent
     */
    public char orderOriginationRaw() {
        return (char) (buffer.getByte(offset + ORDER_ORIGINATION_OFFSET) & 0xFF);
    }

    /**
     * Whether an algorithm was involved in the investment decision or execution of this order
     *
     * @return the value, or null when the protocol declares none for {@link #algorithmicIndicatorRaw()}
     */
    public AlgorithmicIndicator algorithmicIndicator() {
        return AlgorithmicIndicator.get(algorithmicIndicatorRaw());
    }

    /**
     * Whether an algorithm was involved in the investment decision or execution of this order
     *
     * @return the value as it was sent
     */
    public char algorithmicIndicatorRaw() {
        return (char) (buffer.getByte(offset + ALGORITHMIC_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * 1st character: MTP Modifier
     *
     * @return the value, or null when the protocol declares none for {@link #mtpModifierRaw()}
     */
    public MtpModifier mtpModifier() {
        return MtpModifier.get(mtpModifierRaw());
    }

    /**
     * 1st character: MTP Modifier
     *
     * @return the value as it was sent
     */
    public char mtpModifierRaw() {
        return (char) (buffer.getByte(offset + MTP_MODIFIER_OFFSET) & 0xFF);
    }

    /**
     * 2nd character: Unique ID Level
     *
     * @return the value, or null when the protocol declares none for {@link #uniqueIdLevelRaw()}
     */
    public UniqueIdLevel uniqueIdLevel() {
        return UniqueIdLevel.get(uniqueIdLevelRaw());
    }

    /**
     * 2nd character: Unique ID Level
     *
     * @return the value as it was sent
     */
    public char uniqueIdLevelRaw() {
        return (char) (buffer.getByte(offset + UNIQUE_ID_LEVEL_OFFSET) & 0xFF);
    }

    /**
     * 3rd character: Trading Group ID (optional), Member specified alphanumeric value
     *
     * @return the character
     */
    public char tradingGroupId() {
        return (char) (buffer.getByte(offset + TRADING_GROUP_ID_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clearingFirm=").append(clearingFirm());
        builder.append(", clearingAccount=").append(clearingAccount());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", symbol=").append(symbol());
        builder.append(", price=").append(price());
        builder.append(", orderQty=").append(orderQty());
        builder.append(", minQty=").append(minQty());
        builder.append(", maxFloor=").append(maxFloor());
        builder.append(", pegDifference=").append(pegDifference());
        builder.append(", expireTime=").append(expireTime());
        RoutingInst routingInst = routingInst();
        if (routingInst == null) {
            builder.append(", routingInst=").append(routingInstRaw());
        }
        else {
            builder.append(", routingInst=").append(routingInst.name());
        }
        builder.append(", bookInst=").append(bookInst());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        OrdType ordType = ordType();
        if (ordType == null) {
            builder.append(", ordType=").append(ordTypeRaw());
        }
        else {
            builder.append(", ordType=").append(ordType.name());
        }
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        ExecInst execInst = execInst();
        if (execInst == null) {
            builder.append(", execInst=").append(execInstRaw());
        }
        else {
            builder.append(", execInst=").append(execInst.name());
        }
        ExtExecInst extExecInst = extExecInst();
        if (extExecInst == null) {
            builder.append(", extExecInst=").append(extExecInstRaw());
        }
        else {
            builder.append(", extExecInst=").append(extExecInst.name());
        }
        DisplayIndicator displayIndicator = displayIndicator();
        if (displayIndicator == null) {
            builder.append(", displayIndicator=").append(displayIndicatorRaw());
        }
        else {
            builder.append(", displayIndicator=").append(displayIndicator.name());
        }
        Capacity capacity = capacity();
        if (capacity == null) {
            builder.append(", capacity=").append(capacityRaw());
        }
        else {
            builder.append(", capacity=").append(capacity.name());
        }
        LiquidityProvision liquidityProvision = liquidityProvision();
        if (liquidityProvision == null) {
            builder.append(", liquidityProvision=").append(liquidityProvisionRaw());
        }
        else {
            builder.append(", liquidityProvision=").append(liquidityProvision.name());
        }
        builder.append(", account=").append(account());
        builder.append(", clientId=").append(clientId());
        builder.append(", investorId=").append(investorId());
        builder.append(", executorId=").append(executorId());
        builder.append(", riskGroupId=").append(riskGroupId());
        ClientQualifiedRole clientQualifiedRole = clientQualifiedRole();
        if (clientQualifiedRole == null) {
            builder.append(", clientQualifiedRole=").append(clientQualifiedRoleRaw());
        }
        else {
            builder.append(", clientQualifiedRole=").append(clientQualifiedRole.name());
        }
        InvestorQualifiedRole investorQualifiedRole = investorQualifiedRole();
        if (investorQualifiedRole == null) {
            builder.append(", investorQualifiedRole=").append(investorQualifiedRoleRaw());
        }
        else {
            builder.append(", investorQualifiedRole=").append(investorQualifiedRole.name());
        }
        ExecutorQualifiedRole executorQualifiedRole = executorQualifiedRole();
        if (executorQualifiedRole == null) {
            builder.append(", executorQualifiedRole=").append(executorQualifiedRoleRaw());
        }
        else {
            builder.append(", executorQualifiedRole=").append(executorQualifiedRole.name());
        }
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
        MtpModifier mtpModifier = mtpModifier();
        if (mtpModifier == null) {
            builder.append(", mtpModifier=").append(mtpModifierRaw());
        }
        else {
            builder.append(", mtpModifier=").append(mtpModifier.name());
        }
        UniqueIdLevel uniqueIdLevel = uniqueIdLevel();
        if (uniqueIdLevel == null) {
            builder.append(", uniqueIdLevel=").append(uniqueIdLevelRaw());
        }
        else {
            builder.append(", uniqueIdLevel=").append(uniqueIdLevel.name());
        }
        builder.append(", tradingGroupId=").append(tradingGroupId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}

package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums.AccountType;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums.Capacity;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums.ClearingMemberClearingIdentifier;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums.OrderType;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums.Qualifier;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums.Side;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums.TimeInForce;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.Codec;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.Message;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.TextView;

/**
 * Represents the OrderAdd message from the OrderEntry protocol.
 *
 * <p>
 * Message used to add new orders to the system
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderAdd extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Add";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 151;

    /**
     * Where {@link #stpId()} starts, from the message's start.
     */
    public static final int STP_ID_OFFSET = 0;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 1;

    /**
     * Where {@link #orderType()} starts, from the message's start.
     */
    public static final int ORDER_TYPE_OFFSET = 5;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 6;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 7;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 8;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #triggerPrice()} starts, from the message's start.
     */
    public static final int TRIGGER_PRICE_OFFSET = 16;

    /**
     * The decimal places of {@link #triggerPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int TRIGGER_PRICE_DECIMALS = 8;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 24;

    /**
     * Where {@link #displayQty()} starts, from the message's start.
     */
    public static final int DISPLAY_QTY_OFFSET = 32;

    /**
     * Where {@link #capacity()} starts, from the message's start.
     */
    public static final int CAPACITY_OFFSET = 40;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 41;

    /**
     * Where {@link #accountType()} starts, from the message's start.
     */
    public static final int ACCOUNT_TYPE_OFFSET = 57;

    /**
     * Where {@link #flags()} starts, from the message's start.
     */
    public static final int FLAGS_OFFSET = 58;

    /**
     * Where {@link #clientShortCode()} starts, from the message's start.
     */
    public static final int CLIENT_SHORT_CODE_OFFSET = 59;

    /**
     * Where {@link #clientQualifier()} starts, from the message's start.
     */
    public static final int CLIENT_QUALIFIER_OFFSET = 63;

    /**
     * Where {@link #executingTraderShortCode()} starts, from the message's start.
     */
    public static final int EXECUTING_TRADER_SHORT_CODE_OFFSET = 64;

    /**
     * Where {@link #executingTraderQualifier()} starts, from the message's start.
     */
    public static final int EXECUTING_TRADER_QUALIFIER_OFFSET = 68;

    /**
     * Where {@link #investmentDecisionMakerShortCode()} starts, from the message's start.
     */
    public static final int INVESTMENT_DECISION_MAKER_SHORT_CODE_OFFSET = 69;

    /**
     * Where {@link #investmentDecisionMakerQualifier()} starts, from the message's start.
     */
    public static final int INVESTMENT_DECISION_MAKER_QUALIFIER_OFFSET = 73;

    /**
     * Where {@link #expire()} starts, from the message's start.
     */
    public static final int EXPIRE_OFFSET = 74;

    /**
     * Where {@link #memo()} starts, from the message's start.
     */
    public static final int MEMO_OFFSET = 82;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 100;

    /**
     * Where {@link #clearingMemberCode()} starts, from the message's start.
     */
    public static final int CLEARING_MEMBER_CODE_OFFSET = 120;

    /**
     * Where {@link #clearingMemberClearingIdentifier()} starts, from the message's start.
     */
    public static final int CLEARING_MEMBER_CLEARING_IDENTIFIER_OFFSET = 140;

    /**
     * Where {@link #execInst()} starts, from the message's start.
     */
    public static final int EXEC_INST_OFFSET = 141;

    /**
     * Where {@link #feeStructureId()} starts, from the message's start.
     */
    public static final int FEE_STRUCTURE_ID_OFFSET = 142;

    /**
     * Where {@link #interestedParty()} starts, from the message's start.
     */
    public static final int INTERESTED_PARTY_OFFSET = 143;

    private final TextView accountView = new TextView(16, (byte) ' ', false, true);

    private final TextView memoView = new TextView(18, (byte) ' ', false, true);

    private final TextView clientOrderIdView = new TextView(20, (byte) ' ', false, true);

    private final TextView clearingMemberCodeView = new TextView(20, (byte) ' ', false, true);

    private final TextView interestedPartyView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderAdd() {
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
     * ID assigned by the client used in the Self Trade Prevention mechanism. Optional: Never required, can be 0 to disable stp
     *
     * @return the value
     */
    public short stpId() {
        return (short) (buffer.getByte(offset + STP_ID_OFFSET) & 0xFF);
    }

    /**
     * ID of the instrument being traded
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the order type
     *
     * @return the value, or null when the protocol declares none for {@link #orderTypeRaw()}
     */
    public OrderType orderType() {
        return OrderType.get(orderTypeRaw());
    }

    /**
     * Indicates the order type
     *
     * @return the value as it was sent
     */
    public short orderTypeRaw() {
        return (short) (buffer.getByte(offset + ORDER_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Indicates the order's time in force (e.g. GTC)
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * Indicates the order's time in force (e.g. GTC)
     *
     * @return the value as it was sent
     */
    public short timeInForceRaw() {
        return (short) (buffer.getByte(offset + TIME_IN_FORCE_OFFSET) & 0xFF);
    }

    /**
     * Indicates the order's side (buy or sell)
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Indicates the order's side (buy or sell)
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Indicates the price of the order
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Indicates the trigger price (Last Trade Price - LTP) after which the order should be added to the order book. Optional: Required for OrderType::StopLimit and OrderType::StopLoss, otherwise 0
     *
     * @return the raw integer, the value times ten to the power of TRIGGER_PRICE_DECIMALS
     */
    public long triggerPrice() {
        return Codec.getLongLE(buffer, offset + TRIGGER_PRICE_OFFSET);
    }

    /**
     * Indicates the quantity of the instrument included in the order
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantity() {
        return Codec.getLongLE(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * Used only for iceberg order. The quantity to be displayed. Optional: Required for OrderType::Iceberg, otherwise 0
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long displayQty() {
        return Codec.getLongLE(buffer, offset + DISPLAY_QTY_OFFSET);
    }

    /**
     * Capacity of the party making the order (either principal or agency)
     *
     * @return the value, or null when the protocol declares none for {@link #capacityRaw()}
     */
    public Capacity capacity() {
        return Capacity.get(capacityRaw());
    }

    /**
     * Capacity of the party making the order (either principal or agency)
     *
     * @return the value as it was sent
     */
    public short capacityRaw() {
        return (short) (buffer.getByte(offset + CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Account number. Optional: Required for AccountType different than Missing, otherwise filled with 0x0
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView account() {
        return accountView.wrap(buffer, offset + ACCOUNT_OFFSET);
    }

    /**
     * Type of account associated with the order
     *
     * @return the value, or null when the protocol declares none for {@link #accountTypeRaw()}
     */
    public AccountType accountType() {
        return AccountType.get(accountTypeRaw());
    }

    /**
     * Type of account associated with the order
     *
     * @return the value as it was sent
     */
    public short accountTypeRaw() {
        return (short) (buffer.getByte(offset + ACCOUNT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Order related flags
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte flags() {
        return buffer.getByte(offset + FLAGS_OFFSET);
    }

    /**
     * Order submitted by any firm providing liquidity to the market
     *
     * @return bit 0 of {@link #flags()}
     */
    public boolean flagsLiquidityProvisionActivity() {
        return (flags() & 1L) != 0L;
    }

    /**
     * Order submitted by Sponsored client using Sponsored Access connectivity
     *
     * @return bit 1 of {@link #flags()}
     */
    public boolean flagsDirectOrSponsoredAccess() {
        return ((flags() >>> 1) & 1L) != 0L;
    }

    /**
     * Order submitted as part of Liquidity Provision Activity by firm which have an agreement with Market
     *
     * @return bit 2 of {@link #flags()}
     */
    public boolean flagsMarketMakerOrSpecialist() {
        return ((flags() >>> 2) & 1L) != 0L;
    }

    /**
     * Bits the schema assigns no meaning to
     *
     * @return bits 3 through 7 of {@link #flags()}
     */
    public int flagsReserved3To() {
        return (int) ((flags() >>> 3) & 0x1FL);
    }

    /**
     * Short code of MiFID participant
     *
     * @return the value
     */
    public long clientShortCode() {
        return Codec.getIntLE(buffer, offset + CLIENT_SHORT_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Qualifier of MiFID participant
     *
     * @return the value, or null when the protocol declares none for {@link #clientQualifierRaw()}
     */
    public Qualifier clientQualifier() {
        return Qualifier.get(clientQualifierRaw());
    }

    /**
     * Qualifier of MiFID participant
     *
     * @return the value as it was sent
     */
    public short clientQualifierRaw() {
        return (short) (buffer.getByte(offset + CLIENT_QUALIFIER_OFFSET) & 0xFF);
    }

    /**
     * Short code of MiFID participant
     *
     * @return the value
     */
    public long executingTraderShortCode() {
        return Codec.getIntLE(buffer, offset + EXECUTING_TRADER_SHORT_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Qualifier of MiFID participant
     *
     * @return the value, or null when the protocol declares none for {@link #executingTraderQualifierRaw()}
     */
    public Qualifier executingTraderQualifier() {
        return Qualifier.get(executingTraderQualifierRaw());
    }

    /**
     * Qualifier of MiFID participant
     *
     * @return the value as it was sent
     */
    public short executingTraderQualifierRaw() {
        return (short) (buffer.getByte(offset + EXECUTING_TRADER_QUALIFIER_OFFSET) & 0xFF);
    }

    /**
     * Short code of MiFID participant
     *
     * @return the value
     */
    public long investmentDecisionMakerShortCode() {
        return Codec.getIntLE(buffer, offset + INVESTMENT_DECISION_MAKER_SHORT_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Qualifier of MiFID participant
     *
     * @return the value, or null when the protocol declares none for {@link #investmentDecisionMakerQualifierRaw()}
     */
    public Qualifier investmentDecisionMakerQualifier() {
        return Qualifier.get(investmentDecisionMakerQualifierRaw());
    }

    /**
     * Qualifier of MiFID participant
     *
     * @return the value as it was sent
     */
    public short investmentDecisionMakerQualifierRaw() {
        return (short) (buffer.getByte(offset + INVESTMENT_DECISION_MAKER_QUALIFIER_OFFSET) & 0xFF);
    }

    /**
     * Expiration time indicating the validity of the order - relevant only when TimeInForce is set to GTD (Good Till Date) or GTT (Good Till Time). Optional: Required for TimeInForce::GTD or TimeInForce::GTT, otherwise 0
     *
     * @return nanoseconds since the Unix epoch
     */
    public long expire() {
        return Codec.getLongLE(buffer, offset + EXPIRE_OFFSET);
    }

    /**
     * Free text. Optional: Never required, if unused filled with 0x0
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView memo() {
        return memoView.wrap(buffer, offset + MEMO_OFFSET);
    }

    /**
     * Arbitrary user provided value associated with the order. Optional: Never required, if unused filled with 0x0
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientOrderId() {
        return clientOrderIdView.wrap(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * Clearing member code. Optional: Never required, if unused filled with 0x0
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingMemberCode() {
        return clearingMemberCodeView.wrap(buffer, offset + CLEARING_MEMBER_CODE_OFFSET);
    }

    /**
     * Clearing member's clearing identifier
     *
     * @return the value, or null when the protocol declares none for {@link #clearingMemberClearingIdentifierRaw()}
     */
    public ClearingMemberClearingIdentifier clearingMemberClearingIdentifier() {
        return ClearingMemberClearingIdentifier.get(clearingMemberClearingIdentifierRaw());
    }

    /**
     * Clearing member's clearing identifier
     *
     * @return the value as it was sent
     */
    public short clearingMemberClearingIdentifierRaw() {
        return (short) (buffer.getByte(offset + CLEARING_MEMBER_CLEARING_IDENTIFIER_OFFSET) & 0xFF);
    }

    /**
     * Instructions for order handling on exchange trading floor
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte execInst() {
        return buffer.getByte(offset + EXEC_INST_OFFSET);
    }

    /**
     * Cancel on connection loss
     *
     * @return bit 0 of {@link #execInst()}
     */
    public boolean execInstCancelOnConnectionLoss() {
        return (execInst() & 1L) != 0L;
    }

    /**
     * Bits the schema assigns no meaning to
     *
     * @return bits 1 through 7 of {@link #execInst()}
     */
    public int execInstReserved1To() {
        return (int) ((execInst() >>> 1) & 0x7FL);
    }

    /**
     * Optional identifier of a fee scheme for billing purposes. Optional: Never required, if unused 0
     *
     * @return the value
     */
    public short feeStructureId() {
        return (short) (buffer.getByte(offset + FEE_STRUCTURE_ID_OFFSET) & 0xFF);
    }

    /**
     * 3rd party interested in this order or trade. Optional: Never required, if unused filled with 0x0
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView interestedParty() {
        return interestedPartyView.wrap(buffer, offset + INTERESTED_PARTY_OFFSET);
    }

    /**
     * 3rd party interested in this order or trade. Optional: Never required, if unused filled with 0x0
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long interestedPartyRaw() {
        return Codec.getLongBE(buffer, offset + INTERESTED_PARTY_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("stpId=").append(stpId());
        builder.append(", instrumentId=").append(instrumentId());
        OrderType orderType = orderType();
        if (orderType == null) {
            builder.append(", orderType=").append(orderTypeRaw());
        }
        else {
            builder.append(", orderType=").append(orderType.name());
        }
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", price=").append(price());
        builder.append(", triggerPrice=").append(triggerPrice());
        builder.append(", quantity=").append(Long.toUnsignedString(quantity()));
        builder.append(", displayQty=").append(Long.toUnsignedString(displayQty()));
        Capacity capacity = capacity();
        if (capacity == null) {
            builder.append(", capacity=").append(capacityRaw());
        }
        else {
            builder.append(", capacity=").append(capacity.name());
        }
        builder.append(", account=").append(account());
        AccountType accountType = accountType();
        if (accountType == null) {
            builder.append(", accountType=").append(accountTypeRaw());
        }
        else {
            builder.append(", accountType=").append(accountType.name());
        }
        builder.append(", flags=").append(flags());
        builder.append(", clientShortCode=").append(clientShortCode());
        Qualifier clientQualifier = clientQualifier();
        if (clientQualifier == null) {
            builder.append(", clientQualifier=").append(clientQualifierRaw());
        }
        else {
            builder.append(", clientQualifier=").append(clientQualifier.name());
        }
        builder.append(", executingTraderShortCode=").append(executingTraderShortCode());
        Qualifier executingTraderQualifier = executingTraderQualifier();
        if (executingTraderQualifier == null) {
            builder.append(", executingTraderQualifier=").append(executingTraderQualifierRaw());
        }
        else {
            builder.append(", executingTraderQualifier=").append(executingTraderQualifier.name());
        }
        builder.append(", investmentDecisionMakerShortCode=").append(investmentDecisionMakerShortCode());
        Qualifier investmentDecisionMakerQualifier = investmentDecisionMakerQualifier();
        if (investmentDecisionMakerQualifier == null) {
            builder.append(", investmentDecisionMakerQualifier=").append(investmentDecisionMakerQualifierRaw());
        }
        else {
            builder.append(", investmentDecisionMakerQualifier=").append(investmentDecisionMakerQualifier.name());
        }
        builder.append(", expire=").append(expire());
        builder.append(", memo=").append(memo());
        builder.append(", clientOrderId=").append(clientOrderId());
        builder.append(", clearingMemberCode=").append(clearingMemberCode());
        ClearingMemberClearingIdentifier clearingMemberClearingIdentifier = clearingMemberClearingIdentifier();
        if (clearingMemberClearingIdentifier == null) {
            builder.append(", clearingMemberClearingIdentifier=").append(clearingMemberClearingIdentifierRaw());
        }
        else {
            builder.append(", clearingMemberClearingIdentifier=").append(clearingMemberClearingIdentifier.name());
        }
        builder.append(", execInst=").append(execInst());
        builder.append(", feeStructureId=").append(feeStructureId());
        builder.append(", interestedParty=").append(interestedParty());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}

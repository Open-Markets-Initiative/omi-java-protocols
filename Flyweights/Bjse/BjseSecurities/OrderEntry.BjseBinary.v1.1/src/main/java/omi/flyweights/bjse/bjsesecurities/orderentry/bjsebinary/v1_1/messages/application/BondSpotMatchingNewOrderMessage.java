package omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application;

import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.enums.CashMargin;
import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.enums.OrdType;
import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.enums.OwnerType;
import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.enums.SettlPeriod;
import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.enums.SettlType;
import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.enums.Side;
import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.enums.TimeInForce;
import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.types.Codec;
import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.types.Flyweight;
import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.types.Message;
import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.types.TextView;

/**
 * Represents the BondSpotMatchingNewOrderMessage message from the OrderEntry protocol.
 *
 * <p>
 * New order for spot bond trading by matching, ApplID 010.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BondSpotMatchingNewOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Bond Spot Matching New Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 131;

    /**
     * Where {@link #applId()} starts, from the message's start.
     */
    public static final int APPL_ID_OFFSET = 0;

    /**
     * Where {@link #submittingPbuid()} starts, from the message's start.
     */
    public static final int SUBMITTING_PBUID_OFFSET = 3;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 9;

    /**
     * Where {@link #securityIdSource()} starts, from the message's start.
     */
    public static final int SECURITY_ID_SOURCE_OFFSET = 17;

    /**
     * Where {@link #ownerType()} starts, from the message's start.
     */
    public static final int OWNER_TYPE_OFFSET = 21;

    /**
     * Where {@link #clearingFirm()} starts, from the message's start.
     */
    public static final int CLEARING_FIRM_OFFSET = 23;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 25;

    /**
     * Where {@link #userInfo()} starts, from the message's start.
     */
    public static final int USER_INFO_OFFSET = 33;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 65;

    /**
     * Where {@link #accountId()} starts, from the message's start.
     */
    public static final int ACCOUNT_ID_OFFSET = 75;

    /**
     * Where {@link #branchId()} starts, from the message's start.
     */
    public static final int BRANCH_ID_OFFSET = 85;

    /**
     * Where {@link #orderRestrictions()} starts, from the message's start.
     */
    public static final int ORDER_RESTRICTIONS_OFFSET = 87;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 91;

    /**
     * Where {@link #ordType()} starts, from the message's start.
     */
    public static final int ORD_TYPE_OFFSET = 92;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 93;

    /**
     * The decimal places of {@link #orderQty()}: its raw integer is the value times ten to this power.
     */
    public static final int ORDER_QTY_DECIMALS = 3;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 101;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 5;

    /**
     * Where {@link #stopPx()} starts, from the message's start.
     */
    public static final int STOP_PX_OFFSET = 109;

    /**
     * The decimal places of {@link #stopPx()}: its raw integer is the value times ten to this power.
     */
    public static final int STOP_PX_DECIMALS = 5;

    /**
     * Where {@link #minQty()} starts, from the message's start.
     */
    public static final int MIN_QTY_OFFSET = 117;

    /**
     * The decimal places of {@link #minQty()}: its raw integer is the value times ten to this power.
     */
    public static final int MIN_QTY_DECIMALS = 3;

    /**
     * Where {@link #maxPriceLevels()} starts, from the message's start.
     */
    public static final int MAX_PRICE_LEVELS_OFFSET = 125;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 127;

    /**
     * Where {@link #cashMargin()} starts, from the message's start.
     */
    public static final int CASH_MARGIN_OFFSET = 128;

    /**
     * Where {@link #settlType()} starts, from the message's start.
     */
    public static final int SETTL_TYPE_OFFSET = 129;

    /**
     * Where {@link #settlPeriod()} starts, from the message's start.
     */
    public static final int SETTL_PERIOD_OFFSET = 130;

    private final TextView applIdView = new TextView(3, (byte) ' ', false, true);

    private final TextView submittingPbuidView = new TextView(6, (byte) ' ', true, true);

    private final TextView securityIdView = new TextView(8, (byte) ' ', true, true);

    private final TextView securityIdSourceView = new TextView(4, (byte) ' ', true, true);

    private final TextView clearingFirmView = new TextView(2, (byte) ' ', false, true);

    private final TextView userInfoView = new TextView(32, (byte) ' ', false, true);

    private final TextView clOrdIdView = new TextView(10, (byte) '0', true, false);

    private final TextView accountIdView = new TextView(10, (byte) ' ', false, true);

    private final TextView branchIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView orderRestrictionsView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BondSpotMatchingNewOrderMessage() {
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
     * Application identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView applId() {
        return applIdView.wrap(buffer, offset + APPL_ID_OFFSET);
    }

    /**
     * Application identifier
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long applIdRaw() {
        return Codec.getUnsigned3BE(buffer, offset + APPL_ID_OFFSET);
    }

    /**
     * Submitting trading unit
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView submittingPbuid() {
        return submittingPbuidView.wrap(buffer, offset + SUBMITTING_PBUID_OFFSET);
    }

    /**
     * Submitting trading unit
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long submittingPbuidRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SUBMITTING_PBUID_OFFSET);
    }

    /**
     * Security code, 6 digits behind 2 leading spaces
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityId() {
        return securityIdView.wrap(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Security code, 6 digits behind 2 leading spaces
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityIdRaw() {
        return Codec.getLongBE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Security code source, 3 digits behind a leading space
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityIdSource() {
        return securityIdSourceView.wrap(buffer, offset + SECURITY_ID_SOURCE_OFFSET);
    }

    /**
     * Security code source, 3 digits behind a leading space
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityIdSourceRaw() {
        return (Codec.getIntBE(buffer, offset + SECURITY_ID_SOURCE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Order owner type
     *
     * @return the value, or null when the protocol declares none for {@link #ownerTypeRaw()}
     */
    public OwnerType ownerType() {
        return OwnerType.get(ownerTypeRaw());
    }

    /**
     * Order owner type
     *
     * @return the value as it was sent
     */
    public int ownerTypeRaw() {
        return Codec.getShortBE(buffer, offset + OWNER_TYPE_OFFSET) & 0xFFFF;
    }

    /**
     * Clearing firm code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingFirm() {
        return clearingFirmView.wrap(buffer, offset + CLEARING_FIRM_OFFSET);
    }

    /**
     * Clearing firm code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingFirmRaw() {
        return (Codec.getShortBE(buffer, offset + CLEARING_FIRM_OFFSET) & 0xFFFFL);
    }

    /**
     * Report time
     *
     * @return the value
     */
    public long transactTime() {
        return Codec.getLongBE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * User private information, printable Ascii only
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView userInfo() {
        return userInfoView.wrap(buffer, offset + USER_INFO_OFFSET);
    }

    /**
     * Client order number, a 10 digit string with leading zeros
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Securities account
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView accountId() {
        return accountIdView.wrap(buffer, offset + ACCOUNT_ID_OFFSET);
    }

    /**
     * Branch identification code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView branchId() {
        return branchIdView.wrap(buffer, offset + BRANCH_ID_OFFSET);
    }

    /**
     * Branch identification code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long branchIdRaw() {
        return (Codec.getShortBE(buffer, offset + BRANCH_ID_OFFSET) & 0xFFFFL);
    }

    /**
     * Order restrictions, up to four codes at once, blank when none: 1 = programmatic trading, E = algorithmic trading
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderRestrictions() {
        return orderRestrictionsView.wrap(buffer, offset + ORDER_RESTRICTIONS_OFFSET);
    }

    /**
     * Order restrictions, up to four codes at once, blank when none: 1 = programmatic trading, E = algorithmic trading
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long orderRestrictionsRaw() {
        return (Codec.getIntBE(buffer, offset + ORDER_RESTRICTIONS_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side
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
     * Order quantity
     *
     * @return the raw integer, the value times ten to the power of ORDER_QTY_DECIMALS
     */
    public long orderQty() {
        return Codec.getLongBE(buffer, offset + ORDER_QTY_OFFSET);
    }

    /**
     * Price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Stop price
     *
     * @return the raw integer, the value times ten to the power of STOP_PX_DECIMALS
     */
    public long stopPx() {
        return Codec.getLongBE(buffer, offset + STOP_PX_OFFSET);
    }

    /**
     * Minimum trade quantity
     *
     * @return the raw integer, the value times ten to the power of MIN_QTY_DECIMALS
     */
    public long minQty() {
        return Codec.getLongBE(buffer, offset + MIN_QTY_OFFSET);
    }

    /**
     * Maximum number of price levels to trade at; 0 means unlimited
     *
     * @return the value
     */
    public int maxPriceLevels() {
        return Codec.getShortBE(buffer, offset + MAX_PRICE_LEVELS_OFFSET) & 0xFFFF;
    }

    /**
     * Time in force type
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * Time in force type
     *
     * @return the value as it was sent
     */
    public char timeInForceRaw() {
        return (char) (buffer.getByte(offset + TIME_IN_FORCE_OFFSET) & 0xFF);
    }

    /**
     * Credit flag
     *
     * @return the value, or null when the protocol declares none for {@link #cashMarginRaw()}
     */
    public CashMargin cashMargin() {
        return CashMargin.get(cashMarginRaw());
    }

    /**
     * Credit flag
     *
     * @return the value as it was sent
     */
    public char cashMarginRaw() {
        return (char) (buffer.getByte(offset + CASH_MARGIN_OFFSET) & 0xFF);
    }

    /**
     * Settlement method
     *
     * @return the value, or null when the protocol declares none for {@link #settlTypeRaw()}
     */
    public SettlType settlType() {
        return SettlType.get(settlTypeRaw());
    }

    /**
     * Settlement method
     *
     * @return the value as it was sent
     */
    public char settlTypeRaw() {
        return (char) (buffer.getByte(offset + SETTL_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Settlement period
     *
     * @return the value, or null when the protocol declares none for {@link #settlPeriodRaw()}
     */
    public SettlPeriod settlPeriod() {
        return SettlPeriod.get(settlPeriodRaw());
    }

    /**
     * Settlement period
     *
     * @return the value as it was sent
     */
    public char settlPeriodRaw() {
        return (char) (buffer.getByte(offset + SETTL_PERIOD_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("applId=").append(applId());
        builder.append(", submittingPbuid=").append(submittingPbuid());
        builder.append(", securityId=").append(securityId());
        builder.append(", securityIdSource=").append(securityIdSource());
        OwnerType ownerType = ownerType();
        if (ownerType == null) {
            builder.append(", ownerType=").append(ownerTypeRaw());
        }
        else {
            builder.append(", ownerType=").append(ownerType.name());
        }
        builder.append(", clearingFirm=").append(clearingFirm());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", userInfo=").append(userInfo());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", accountId=").append(accountId());
        builder.append(", branchId=").append(branchId());
        builder.append(", orderRestrictions=").append(orderRestrictions());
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
        builder.append(", orderQty=").append(orderQty());
        builder.append(", price=").append(price());
        builder.append(", stopPx=").append(stopPx());
        builder.append(", minQty=").append(minQty());
        builder.append(", maxPriceLevels=").append(maxPriceLevels());
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        CashMargin cashMargin = cashMargin();
        if (cashMargin == null) {
            builder.append(", cashMargin=").append(cashMarginRaw());
        }
        else {
            builder.append(", cashMargin=").append(cashMargin.name());
        }
        SettlType settlType = settlType();
        if (settlType == null) {
            builder.append(", settlType=").append(settlTypeRaw());
        }
        else {
            builder.append(", settlType=").append(settlType.name());
        }
        SettlPeriod settlPeriod = settlPeriod();
        if (settlPeriod == null) {
            builder.append(", settlPeriod=").append(settlPeriodRaw());
        }
        else {
            builder.append(", settlPeriod=").append(settlPeriod.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}

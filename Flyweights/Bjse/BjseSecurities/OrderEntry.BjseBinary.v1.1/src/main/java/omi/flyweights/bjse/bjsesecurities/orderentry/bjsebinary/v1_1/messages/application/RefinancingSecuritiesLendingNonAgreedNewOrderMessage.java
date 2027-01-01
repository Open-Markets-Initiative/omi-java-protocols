package omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application;

import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.enums.ExpirationType;
import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.enums.OrdType;
import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.enums.OwnerType;
import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.enums.Side;
import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.types.Codec;
import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.types.Flyweight;
import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.types.Message;
import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.types.TextView;

/**
 * Represents the RefinancingSecuritiesLendingNonAgreedNewOrderMessage message from the OrderEntry protocol.
 *
 * <p>
 * New order for refinancing securities lending without agreement, ApplID 050. Not yet enabled.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RefinancingSecuritiesLendingNonAgreedNewOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Refinancing Securities Lending Non Agreed New Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 114;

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
     * Where {@link #expirationDays()} starts, from the message's start.
     */
    public static final int EXPIRATION_DAYS_OFFSET = 109;

    /**
     * Where {@link #expirationType()} starts, from the message's start.
     */
    public static final int EXPIRATION_TYPE_OFFSET = 111;

    /**
     * Where {@link #shareProperty()} starts, from the message's start.
     */
    public static final int SHARE_PROPERTY_OFFSET = 112;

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

    private final TextView sharePropertyView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RefinancingSecuritiesLendingNonAgreedNewOrderMessage() {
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
     * Term in days
     *
     * @return the value
     */
    public int expirationDays() {
        return Codec.getShortBE(buffer, offset + EXPIRATION_DAYS_OFFSET) & 0xFFFF;
    }

    /**
     * Term type
     *
     * @return the value, or null when the protocol declares none for {@link #expirationTypeRaw()}
     */
    public ExpirationType expirationType() {
        return ExpirationType.get(expirationTypeRaw());
    }

    /**
     * Term type
     *
     * @return the value as it was sent
     */
    public short expirationTypeRaw() {
        return (short) (buffer.getByte(offset + EXPIRATION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Share property
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView shareProperty() {
        return sharePropertyView.wrap(buffer, offset + SHARE_PROPERTY_OFFSET);
    }

    /**
     * Share property
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long sharePropertyRaw() {
        return (Codec.getShortBE(buffer, offset + SHARE_PROPERTY_OFFSET) & 0xFFFFL);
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
        builder.append(", expirationDays=").append(expirationDays());
        ExpirationType expirationType = expirationType();
        if (expirationType == null) {
            builder.append(", expirationType=").append(expirationTypeRaw());
        }
        else {
            builder.append(", expirationType=").append(expirationType.name());
        }
        builder.append(", shareProperty=").append(shareProperty());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}

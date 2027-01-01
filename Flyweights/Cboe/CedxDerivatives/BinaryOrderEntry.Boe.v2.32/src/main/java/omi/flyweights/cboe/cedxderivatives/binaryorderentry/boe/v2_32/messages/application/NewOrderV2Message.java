package omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.messages.application;

import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.AccountType;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.AlgorithmicIndicator;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.Capacity;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.ClientId;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.CustOrderHandlingInst;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.ExtExecInst;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.LiquidityProvision;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.OpenClose;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.OrdType;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.OrderOrigination;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.Side;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.TimeInForce;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.types.Codec;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.types.Flyweight;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.types.Message;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.types.TextView;

/**
 * Represents the NewOrderV2Message message from the BinaryOrderEntry protocol.
 *
 * <p>
 * New Order V2 Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewOrderV2Message extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Order V 2 Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 26;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 0;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 20;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 21;

    /**
     * Where {@link #numberOfNewOrderV2Bitfields()} starts, from the message's start.
     */
    public static final int NUMBER_OF_NEW_ORDER_V2_BITFIELDS_OFFSET = 25;

    /**
     * Where {@link #newOrderV2Bitfield1()} starts, from the message's start.
     */
    public static final int NEW_ORDER_V2_BITFIELD_1_OFFSET = 26;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * The decimal places of {@link #stopPx()}: its raw integer is the value times ten to this power.
     */
    public static final int STOP_PX_DECIMALS = 4;

    /**
     * The decimal places of {@link #drillThruProtection()}: its raw integer is the value times ten to this power.
     */
    public static final int DRILL_THRU_PROTECTION_DECIMALS = 4;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingAccountView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView symbolLongView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView securityIdView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView accountView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView preventMatchView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView riskResetView = new TextView(8, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewOrderV2Message() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire, its optional members that are on it.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     */
    @Override
    public int byteLength() {
        long length = MINIMUM_BYTE_LENGTH;
        if (end - offset < length) {
            return (int) length;
        }
        if (hasNewOrderV2Bitfield1()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasNewOrderV2Bitfield2()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasNewOrderV2Bitfield3()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasNewOrderV2Bitfield4()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasNewOrderV2Bitfield5()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasNewOrderV2Bitfield6()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasNewOrderV2Bitfield7()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasNewOrderV2Bitfield8()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasNewOrderV2Bitfield9()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasClearingFirm()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasClearingAccount()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPrice()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrdType()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTimeInForce()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMinQty()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasSymbolLong()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasIdSource()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasSecurityId()) {
            length += 16;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCapacity()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasAccount()) {
            length += 16;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPreventMatch()) {
            length += 3;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasExpireTime()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasRiskReset()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOpenClose()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLiquidityProvision()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasExtExecInst()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasClientId()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasInvestorId()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasExecutorId()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderOrigination()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasStopPx()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasAuctionId()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasAlgorithmicIndicator()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCustomGroupId()) {
            length += 2;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasClientQualifiedRole()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasInvestorQualifiedRole()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasExecutorQualifiedRole()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCustOrderHandlingInst()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasAccountType()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasDrillThruProtection()) {
            length += 8;
        }
        return (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Corresponds to ClOrdID (11) in Cboe FIX. Day-unique ID chosen by the client. Characters in the ASCII range 33–126 are allowed, except for comma, semicolon, and pipe (—). A leading tilde (˜) cannot be sent on any ClOrdID and will result in a reject. These are reserved for internal use by Cboe and could be received as a result of a system-generated ClOrdID. If the ClOrdID matches a live order, the order will be rejected as a duplicate. Note: Cboe only enforces uniqueness of ClOrdID values among currently live or- ders. However, we strongly recommend that you keep your ClOrdID values at least day- unique.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Corresponds to Side (54) in Cboe FIX. 1 = Buy 2 = Sell
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Corresponds to Side (54) in Cboe FIX. 1 = Buy 2 = Sell
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Corresponds to OrderQty (38) in Cboe FIX. Order quantity. System limit is 999,999 con- tracts.
     *
     * @return the value
     */
    public long orderQty() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of bitfields that follow; the fields they gate are appended.
     *
     * @return the value
     */
    public short numberOfNewOrderV2Bitfields() {
        return (short) (buffer.getByte(offset + NUMBER_OF_NEW_ORDER_V2_BITFIELDS_OFFSET) & 0xFF);
    }

    /**
     * Gets whether {@link #newOrderV2Bitfield1()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasNewOrderV2Bitfield1() {
        return numberOfNewOrderV2Bitfields() >= 1L;
    }

    /**
     * BitSet NewOrderV2 byte 1.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasNewOrderV2Bitfield1()} says it is not on the wire
     */
    public byte newOrderV2Bitfield1() {
        if (!hasNewOrderV2Bitfield1()) {
            throw new IllegalStateException("New Order V 2 Bitfield 1 is not on the wire");
        }
        return buffer.getByte(offset + NEW_ORDER_V2_BITFIELD_1_OFFSET);
    }

    /**
     * New Order V 2 Bitfield 1 Clearing Firm
     *
     * @return bit 0 of {@link #newOrderV2Bitfield1()}
     */
    public boolean newOrderV2Bitfield1NewOrderV2Bitfield1ClearingFirm() {
        return (newOrderV2Bitfield1() & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 1 Clearing Account
     *
     * @return bit 1 of {@link #newOrderV2Bitfield1()}
     */
    public boolean newOrderV2Bitfield1NewOrderV2Bitfield1ClearingAccount() {
        return ((newOrderV2Bitfield1() >>> 1) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 1 Price
     *
     * @return bit 2 of {@link #newOrderV2Bitfield1()}
     */
    public boolean newOrderV2Bitfield1NewOrderV2Bitfield1Price() {
        return ((newOrderV2Bitfield1() >>> 2) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 1 Exec Inst
     *
     * @return bit 3 of {@link #newOrderV2Bitfield1()}
     */
    public boolean newOrderV2Bitfield1NewOrderV2Bitfield1ExecInst() {
        return ((newOrderV2Bitfield1() >>> 3) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 1 Ord Type
     *
     * @return bit 4 of {@link #newOrderV2Bitfield1()}
     */
    public boolean newOrderV2Bitfield1NewOrderV2Bitfield1OrdType() {
        return ((newOrderV2Bitfield1() >>> 4) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 1 Time In Force
     *
     * @return bit 5 of {@link #newOrderV2Bitfield1()}
     */
    public boolean newOrderV2Bitfield1NewOrderV2Bitfield1TimeInForce() {
        return ((newOrderV2Bitfield1() >>> 5) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 1 Min Qty
     *
     * @return bit 6 of {@link #newOrderV2Bitfield1()}
     */
    public boolean newOrderV2Bitfield1NewOrderV2Bitfield1MinQty() {
        return ((newOrderV2Bitfield1() >>> 6) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 1 Max Floor
     *
     * @return bit 7 of {@link #newOrderV2Bitfield1()}
     */
    public boolean newOrderV2Bitfield1NewOrderV2Bitfield1MaxFloor() {
        return ((newOrderV2Bitfield1() >>> 7) & 1L) != 0L;
    }

    /**
     * Gets whether {@link #newOrderV2Bitfield2()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasNewOrderV2Bitfield2() {
        return numberOfNewOrderV2Bitfields() >= 2L;
    }

    /**
     * BitSet NewOrderV2 byte 2.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasNewOrderV2Bitfield2()} says it is not on the wire
     */
    public byte newOrderV2Bitfield2() {
        if (!hasNewOrderV2Bitfield2()) {
            throw new IllegalStateException("New Order V 2 Bitfield 2 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfNewOrderV2Bitfield2());
    }

    /**
     * New Order V 2 Bitfield 2 Symbol
     *
     * @return bit 0 of {@link #newOrderV2Bitfield2()}
     */
    public boolean newOrderV2Bitfield2NewOrderV2Bitfield2Symbol() {
        return (newOrderV2Bitfield2() & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 2 Symbol Sfx
     *
     * @return bit 1 of {@link #newOrderV2Bitfield2()}
     */
    public boolean newOrderV2Bitfield2NewOrderV2Bitfield2SymbolSfx() {
        return ((newOrderV2Bitfield2() >>> 1) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 2 Currency
     *
     * @return bit 2 of {@link #newOrderV2Bitfield2()}
     */
    public boolean newOrderV2Bitfield2NewOrderV2Bitfield2Currency() {
        return ((newOrderV2Bitfield2() >>> 2) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 2 Id Source
     *
     * @return bit 3 of {@link #newOrderV2Bitfield2()}
     */
    public boolean newOrderV2Bitfield2NewOrderV2Bitfield2IdSource() {
        return ((newOrderV2Bitfield2() >>> 3) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 2 Security Id
     *
     * @return bit 4 of {@link #newOrderV2Bitfield2()}
     */
    public boolean newOrderV2Bitfield2NewOrderV2Bitfield2SecurityId() {
        return ((newOrderV2Bitfield2() >>> 4) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 2 Security Exchange
     *
     * @return bit 5 of {@link #newOrderV2Bitfield2()}
     */
    public boolean newOrderV2Bitfield2NewOrderV2Bitfield2SecurityExchange() {
        return ((newOrderV2Bitfield2() >>> 5) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 2 Capacity
     *
     * @return bit 6 of {@link #newOrderV2Bitfield2()}
     */
    public boolean newOrderV2Bitfield2NewOrderV2Bitfield2Capacity() {
        return ((newOrderV2Bitfield2() >>> 6) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 2 Routing Inst
     *
     * @return bit 7 of {@link #newOrderV2Bitfield2()}
     */
    public boolean newOrderV2Bitfield2NewOrderV2Bitfield2RoutingInst() {
        return ((newOrderV2Bitfield2() >>> 7) & 1L) != 0L;
    }

    private int offsetOfNewOrderV2Bitfield2() {
        return 26 + (hasNewOrderV2Bitfield1() ? 1 : 0);
    }

    /**
     * Gets whether {@link #newOrderV2Bitfield3()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasNewOrderV2Bitfield3() {
        return numberOfNewOrderV2Bitfields() >= 3L;
    }

    /**
     * BitSet NewOrderV2 byte 3.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasNewOrderV2Bitfield3()} says it is not on the wire
     */
    public byte newOrderV2Bitfield3() {
        if (!hasNewOrderV2Bitfield3()) {
            throw new IllegalStateException("New Order V 2 Bitfield 3 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfNewOrderV2Bitfield3());
    }

    /**
     * New Order V 2 Bitfield 3 Account
     *
     * @return bit 0 of {@link #newOrderV2Bitfield3()}
     */
    public boolean newOrderV2Bitfield3NewOrderV2Bitfield3Account() {
        return (newOrderV2Bitfield3() & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 3 Display Indicator
     *
     * @return bit 1 of {@link #newOrderV2Bitfield3()}
     */
    public boolean newOrderV2Bitfield3NewOrderV2Bitfield3DisplayIndicator() {
        return ((newOrderV2Bitfield3() >>> 1) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 3 Max Remove Pct
     *
     * @return bit 2 of {@link #newOrderV2Bitfield3()}
     */
    public boolean newOrderV2Bitfield3NewOrderV2Bitfield3MaxRemovePct() {
        return ((newOrderV2Bitfield3() >>> 2) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 3 Discretion Amount
     *
     * @return bit 3 of {@link #newOrderV2Bitfield3()}
     */
    public boolean newOrderV2Bitfield3NewOrderV2Bitfield3DiscretionAmount() {
        return ((newOrderV2Bitfield3() >>> 3) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 3 Peg Difference
     *
     * @return bit 4 of {@link #newOrderV2Bitfield3()}
     */
    public boolean newOrderV2Bitfield3NewOrderV2Bitfield3PegDifference() {
        return ((newOrderV2Bitfield3() >>> 4) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 3 Prevent Match
     *
     * @return bit 5 of {@link #newOrderV2Bitfield3()}
     */
    public boolean newOrderV2Bitfield3NewOrderV2Bitfield3PreventMatch() {
        return ((newOrderV2Bitfield3() >>> 5) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 3 Locate Required
     *
     * @return bit 6 of {@link #newOrderV2Bitfield3()}
     */
    public boolean newOrderV2Bitfield3NewOrderV2Bitfield3LocateRequired() {
        return ((newOrderV2Bitfield3() >>> 6) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 3 Expire Time
     *
     * @return bit 7 of {@link #newOrderV2Bitfield3()}
     */
    public boolean newOrderV2Bitfield3NewOrderV2Bitfield3ExpireTime() {
        return ((newOrderV2Bitfield3() >>> 7) & 1L) != 0L;
    }

    private int offsetOfNewOrderV2Bitfield3() {
        return 26 + (hasNewOrderV2Bitfield1() ? 1 : 0) + (hasNewOrderV2Bitfield2() ? 1 : 0);
    }

    /**
     * Gets whether {@link #newOrderV2Bitfield4()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasNewOrderV2Bitfield4() {
        return numberOfNewOrderV2Bitfields() >= 4L;
    }

    /**
     * BitSet NewOrderV2 byte 4.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasNewOrderV2Bitfield4()} says it is not on the wire
     */
    public byte newOrderV2Bitfield4() {
        if (!hasNewOrderV2Bitfield4()) {
            throw new IllegalStateException("New Order V 2 Bitfield 4 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfNewOrderV2Bitfield4());
    }

    /**
     * New Order V 2 Bitfield 4 Maturity Date
     *
     * @return bit 0 of {@link #newOrderV2Bitfield4()}
     */
    public boolean newOrderV2Bitfield4NewOrderV2Bitfield4MaturityDate() {
        return (newOrderV2Bitfield4() & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 4 Strike Price
     *
     * @return bit 1 of {@link #newOrderV2Bitfield4()}
     */
    public boolean newOrderV2Bitfield4NewOrderV2Bitfield4StrikePrice() {
        return ((newOrderV2Bitfield4() >>> 1) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 4 Put Or Call
     *
     * @return bit 2 of {@link #newOrderV2Bitfield4()}
     */
    public boolean newOrderV2Bitfield4NewOrderV2Bitfield4PutOrCall() {
        return ((newOrderV2Bitfield4() >>> 2) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 4 Risk Reset
     *
     * @return bit 3 of {@link #newOrderV2Bitfield4()}
     */
    public boolean newOrderV2Bitfield4NewOrderV2Bitfield4RiskReset() {
        return ((newOrderV2Bitfield4() >>> 3) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 4 Open Close
     *
     * @return bit 4 of {@link #newOrderV2Bitfield4()}
     */
    public boolean newOrderV2Bitfield4NewOrderV2Bitfield4OpenClose() {
        return ((newOrderV2Bitfield4() >>> 4) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 4 Cmta Number
     *
     * @return bit 5 of {@link #newOrderV2Bitfield4()}
     */
    public boolean newOrderV2Bitfield4NewOrderV2Bitfield4CmtaNumber() {
        return ((newOrderV2Bitfield4() >>> 5) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 4 Target Party Id
     *
     * @return bit 6 of {@link #newOrderV2Bitfield4()}
     */
    public boolean newOrderV2Bitfield4NewOrderV2Bitfield4TargetPartyId() {
        return ((newOrderV2Bitfield4() >>> 6) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 4 Liquidity Provision
     *
     * @return bit 7 of {@link #newOrderV2Bitfield4()}
     */
    public boolean newOrderV2Bitfield4NewOrderV2Bitfield4LiquidityProvision() {
        return ((newOrderV2Bitfield4() >>> 7) & 1L) != 0L;
    }

    private int offsetOfNewOrderV2Bitfield4() {
        return 26 + (hasNewOrderV2Bitfield1() ? 1 : 0) + (hasNewOrderV2Bitfield2() ? 1 : 0) + (hasNewOrderV2Bitfield3() ? 1 : 0);
    }

    /**
     * Gets whether {@link #newOrderV2Bitfield5()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasNewOrderV2Bitfield5() {
        return numberOfNewOrderV2Bitfields() >= 5L;
    }

    /**
     * BitSet NewOrderV2 byte 5.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasNewOrderV2Bitfield5()} says it is not on the wire
     */
    public byte newOrderV2Bitfield5() {
        if (!hasNewOrderV2Bitfield5()) {
            throw new IllegalStateException("New Order V 2 Bitfield 5 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfNewOrderV2Bitfield5());
    }

    /**
     * New Order V 2 Bitfield 5 Reserved
     *
     * @return bit 0 of {@link #newOrderV2Bitfield5()}
     */
    public boolean newOrderV2Bitfield5NewOrderV2Bitfield5Reserved() {
        return (newOrderV2Bitfield5() & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 5 Attributed Quote
     *
     * @return bit 1 of {@link #newOrderV2Bitfield5()}
     */
    public boolean newOrderV2Bitfield5NewOrderV2Bitfield5AttributedQuote() {
        return ((newOrderV2Bitfield5() >>> 1) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 5 Booking Type
     *
     * @return bit 2 of {@link #newOrderV2Bitfield5()}
     */
    public boolean newOrderV2Bitfield5NewOrderV2Bitfield5BookingType() {
        return ((newOrderV2Bitfield5() >>> 2) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 5 Ext Exec Inst
     *
     * @return bit 3 of {@link #newOrderV2Bitfield5()}
     */
    public boolean newOrderV2Bitfield5NewOrderV2Bitfield5ExtExecInst() {
        return ((newOrderV2Bitfield5() >>> 3) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 5 Client Id
     *
     * @return bit 4 of {@link #newOrderV2Bitfield5()}
     */
    public boolean newOrderV2Bitfield5NewOrderV2Bitfield5ClientId() {
        return ((newOrderV2Bitfield5() >>> 4) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 5 Investor Id
     *
     * @return bit 5 of {@link #newOrderV2Bitfield5()}
     */
    public boolean newOrderV2Bitfield5NewOrderV2Bitfield5InvestorId() {
        return ((newOrderV2Bitfield5() >>> 5) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 5 Executor Id
     *
     * @return bit 6 of {@link #newOrderV2Bitfield5()}
     */
    public boolean newOrderV2Bitfield5NewOrderV2Bitfield5ExecutorId() {
        return ((newOrderV2Bitfield5() >>> 6) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 5 Order Origination
     *
     * @return bit 7 of {@link #newOrderV2Bitfield5()}
     */
    public boolean newOrderV2Bitfield5NewOrderV2Bitfield5OrderOrigination() {
        return ((newOrderV2Bitfield5() >>> 7) & 1L) != 0L;
    }

    private int offsetOfNewOrderV2Bitfield5() {
        return 26 + (hasNewOrderV2Bitfield1() ? 1 : 0) + (hasNewOrderV2Bitfield2() ? 1 : 0) + (hasNewOrderV2Bitfield3() ? 1 : 0) + (hasNewOrderV2Bitfield4() ? 1 : 0);
    }

    /**
     * Gets whether {@link #newOrderV2Bitfield6()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasNewOrderV2Bitfield6() {
        return numberOfNewOrderV2Bitfields() >= 6L;
    }

    /**
     * BitSet NewOrderV2 byte 6.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasNewOrderV2Bitfield6()} says it is not on the wire
     */
    public byte newOrderV2Bitfield6() {
        if (!hasNewOrderV2Bitfield6()) {
            throw new IllegalStateException("New Order V 2 Bitfield 6 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfNewOrderV2Bitfield6());
    }

    /**
     * New Order V 2 Bitfield 6 Display Range
     *
     * @return bit 0 of {@link #newOrderV2Bitfield6()}
     */
    public boolean newOrderV2Bitfield6NewOrderV2Bitfield6DisplayRange() {
        return (newOrderV2Bitfield6() & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 6 Stop Px
     *
     * @return bit 1 of {@link #newOrderV2Bitfield6()}
     */
    public boolean newOrderV2Bitfield6NewOrderV2Bitfield6StopPx() {
        return ((newOrderV2Bitfield6() >>> 1) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 6 Rout Strategy
     *
     * @return bit 2 of {@link #newOrderV2Bitfield6()}
     */
    public boolean newOrderV2Bitfield6NewOrderV2Bitfield6RoutStrategy() {
        return ((newOrderV2Bitfield6() >>> 2) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 6 Route Delivery Method
     *
     * @return bit 3 of {@link #newOrderV2Bitfield6()}
     */
    public boolean newOrderV2Bitfield6NewOrderV2Bitfield6RouteDeliveryMethod() {
        return ((newOrderV2Bitfield6() >>> 3) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 6 Ex Destination
     *
     * @return bit 4 of {@link #newOrderV2Bitfield6()}
     */
    public boolean newOrderV2Bitfield6NewOrderV2Bitfield6ExDestination() {
        return ((newOrderV2Bitfield6() >>> 4) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 6 Echo Text
     *
     * @return bit 5 of {@link #newOrderV2Bitfield6()}
     */
    public boolean newOrderV2Bitfield6NewOrderV2Bitfield6EchoText() {
        return ((newOrderV2Bitfield6() >>> 5) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 6 Auction Id
     *
     * @return bit 6 of {@link #newOrderV2Bitfield6()}
     */
    public boolean newOrderV2Bitfield6NewOrderV2Bitfield6AuctionId() {
        return ((newOrderV2Bitfield6() >>> 6) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 6 Routing Firm Id
     *
     * @return bit 7 of {@link #newOrderV2Bitfield6()}
     */
    public boolean newOrderV2Bitfield6NewOrderV2Bitfield6RoutingFirmId() {
        return ((newOrderV2Bitfield6() >>> 7) & 1L) != 0L;
    }

    private int offsetOfNewOrderV2Bitfield6() {
        return 26 + (hasNewOrderV2Bitfield1() ? 1 : 0) + (hasNewOrderV2Bitfield2() ? 1 : 0) + (hasNewOrderV2Bitfield3() ? 1 : 0) + (hasNewOrderV2Bitfield4() ? 1 : 0) + (hasNewOrderV2Bitfield5() ? 1 : 0);
    }

    /**
     * Gets whether {@link #newOrderV2Bitfield7()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasNewOrderV2Bitfield7() {
        return numberOfNewOrderV2Bitfields() >= 7L;
    }

    /**
     * BitSet NewOrderV2 byte 7.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasNewOrderV2Bitfield7()} says it is not on the wire
     */
    public byte newOrderV2Bitfield7() {
        if (!hasNewOrderV2Bitfield7()) {
            throw new IllegalStateException("New Order V 2 Bitfield 7 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfNewOrderV2Bitfield7());
    }

    /**
     * New Order V 2 Bitfield 7 Algorithmic Indicator
     *
     * @return bit 0 of {@link #newOrderV2Bitfield7()}
     */
    public boolean newOrderV2Bitfield7NewOrderV2Bitfield7AlgorithmicIndicator() {
        return (newOrderV2Bitfield7() & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 7 Custom Group Id
     *
     * @return bit 1 of {@link #newOrderV2Bitfield7()}
     */
    public boolean newOrderV2Bitfield7NewOrderV2Bitfield7CustomGroupId() {
        return ((newOrderV2Bitfield7() >>> 1) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 7 Client Qualified Role
     *
     * @return bit 2 of {@link #newOrderV2Bitfield7()}
     */
    public boolean newOrderV2Bitfield7NewOrderV2Bitfield7ClientQualifiedRole() {
        return ((newOrderV2Bitfield7() >>> 2) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 7 Investor Qualified Role
     *
     * @return bit 3 of {@link #newOrderV2Bitfield7()}
     */
    public boolean newOrderV2Bitfield7NewOrderV2Bitfield7InvestorQualifiedRole() {
        return ((newOrderV2Bitfield7() >>> 3) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 7 Executor Qualified Role
     *
     * @return bit 4 of {@link #newOrderV2Bitfield7()}
     */
    public boolean newOrderV2Bitfield7NewOrderV2Bitfield7ExecutorQualifiedRole() {
        return ((newOrderV2Bitfield7() >>> 4) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 7 Cti Code
     *
     * @return bit 5 of {@link #newOrderV2Bitfield7()}
     */
    public boolean newOrderV2Bitfield7NewOrderV2Bitfield7CtiCode() {
        return ((newOrderV2Bitfield7() >>> 5) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 7 Manual Order Indicator
     *
     * @return bit 6 of {@link #newOrderV2Bitfield7()}
     */
    public boolean newOrderV2Bitfield7NewOrderV2Bitfield7ManualOrderIndicator() {
        return ((newOrderV2Bitfield7() >>> 6) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 7 Operator Id
     *
     * @return bit 7 of {@link #newOrderV2Bitfield7()}
     */
    public boolean newOrderV2Bitfield7NewOrderV2Bitfield7OperatorId() {
        return ((newOrderV2Bitfield7() >>> 7) & 1L) != 0L;
    }

    private int offsetOfNewOrderV2Bitfield7() {
        return 26 + (hasNewOrderV2Bitfield1() ? 1 : 0) + (hasNewOrderV2Bitfield2() ? 1 : 0) + (hasNewOrderV2Bitfield3() ? 1 : 0) + (hasNewOrderV2Bitfield4() ? 1 : 0) + (hasNewOrderV2Bitfield5() ? 1 : 0) + (hasNewOrderV2Bitfield6() ? 1 : 0);
    }

    /**
     * Gets whether {@link #newOrderV2Bitfield8()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasNewOrderV2Bitfield8() {
        return numberOfNewOrderV2Bitfields() >= 8L;
    }

    /**
     * BitSet NewOrderV2 byte 8.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasNewOrderV2Bitfield8()} says it is not on the wire
     */
    public byte newOrderV2Bitfield8() {
        if (!hasNewOrderV2Bitfield8()) {
            throw new IllegalStateException("New Order V 2 Bitfield 8 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfNewOrderV2Bitfield8());
    }

    /**
     * New Order V 2 Bitfield 8 Quote Room Id
     *
     * @return bit 0 of {@link #newOrderV2Bitfield8()}
     */
    public boolean newOrderV2Bitfield8NewOrderV2Bitfield8QuoteRoomId() {
        return (newOrderV2Bitfield8() & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 8 Si Indicator
     *
     * @return bit 1 of {@link #newOrderV2Bitfield8()}
     */
    public boolean newOrderV2Bitfield8NewOrderV2Bitfield8SiIndicator() {
        return ((newOrderV2Bitfield8() >>> 1) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 8 Clearing Optional Data
     *
     * @return bit 2 of {@link #newOrderV2Bitfield8()}
     */
    public boolean newOrderV2Bitfield8NewOrderV2Bitfield8ClearingOptionalData() {
        return ((newOrderV2Bitfield8() >>> 2) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 8 Client Id Attr
     *
     * @return bit 3 of {@link #newOrderV2Bitfield8()}
     */
    public boolean newOrderV2Bitfield8NewOrderV2Bitfield8ClientIdAttr() {
        return ((newOrderV2Bitfield8() >>> 3) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 8 Frequent Trader Id
     *
     * @return bit 4 of {@link #newOrderV2Bitfield8()}
     */
    public boolean newOrderV2Bitfield8NewOrderV2Bitfield8FrequentTraderId() {
        return ((newOrderV2Bitfield8() >>> 4) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 8 Compression
     *
     * @return bit 5 of {@link #newOrderV2Bitfield8()}
     */
    public boolean newOrderV2Bitfield8NewOrderV2Bitfield8Compression() {
        return ((newOrderV2Bitfield8() >>> 5) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 8 Floor Destination
     *
     * @return bit 6 of {@link #newOrderV2Bitfield8()}
     */
    public boolean newOrderV2Bitfield8NewOrderV2Bitfield8FloorDestination() {
        return ((newOrderV2Bitfield8() >>> 6) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 8 Floor Routing Inst
     *
     * @return bit 7 of {@link #newOrderV2Bitfield8()}
     */
    public boolean newOrderV2Bitfield8NewOrderV2Bitfield8FloorRoutingInst() {
        return ((newOrderV2Bitfield8() >>> 7) & 1L) != 0L;
    }

    private int offsetOfNewOrderV2Bitfield8() {
        return 26 + (hasNewOrderV2Bitfield1() ? 1 : 0) + (hasNewOrderV2Bitfield2() ? 1 : 0) + (hasNewOrderV2Bitfield3() ? 1 : 0) + (hasNewOrderV2Bitfield4() ? 1 : 0) + (hasNewOrderV2Bitfield5() ? 1 : 0) + (hasNewOrderV2Bitfield6() ? 1 : 0) + (hasNewOrderV2Bitfield7() ? 1 : 0);
    }

    /**
     * Gets whether {@link #newOrderV2Bitfield9()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasNewOrderV2Bitfield9() {
        return numberOfNewOrderV2Bitfields() >= 9L;
    }

    /**
     * BitSet NewOrderV2 byte 9.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasNewOrderV2Bitfield9()} says it is not on the wire
     */
    public byte newOrderV2Bitfield9() {
        if (!hasNewOrderV2Bitfield9()) {
            throw new IllegalStateException("New Order V 2 Bitfield 9 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfNewOrderV2Bitfield9());
    }

    /**
     * New Order V 2 Bitfield 9 Order Origin
     *
     * @return bit 0 of {@link #newOrderV2Bitfield9()}
     */
    public boolean newOrderV2Bitfield9NewOrderV2Bitfield9OrderOrigin() {
        return (newOrderV2Bitfield9() & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 9 Ors
     *
     * @return bit 1 of {@link #newOrderV2Bitfield9()}
     */
    public boolean newOrderV2Bitfield9NewOrderV2Bitfield9Ors() {
        return ((newOrderV2Bitfield9() >>> 1) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 9 Price Type
     *
     * @return bit 2 of {@link #newOrderV2Bitfield9()}
     */
    public boolean newOrderV2Bitfield9NewOrderV2Bitfield9PriceType() {
        return ((newOrderV2Bitfield9() >>> 2) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 9 Trading Session Id
     *
     * @return bit 3 of {@link #newOrderV2Bitfield9()}
     */
    public boolean newOrderV2Bitfield9NewOrderV2Bitfield9TradingSessionId() {
        return ((newOrderV2Bitfield9() >>> 3) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 9 Cust Order Handling Inst
     *
     * @return bit 4 of {@link #newOrderV2Bitfield9()}
     */
    public boolean newOrderV2Bitfield9NewOrderV2Bitfield9CustOrderHandlingInst() {
        return ((newOrderV2Bitfield9() >>> 4) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 9 Account Type
     *
     * @return bit 5 of {@link #newOrderV2Bitfield9()}
     */
    public boolean newOrderV2Bitfield9NewOrderV2Bitfield9AccountType() {
        return ((newOrderV2Bitfield9() >>> 5) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 9 Cross Trade Flag
     *
     * @return bit 6 of {@link #newOrderV2Bitfield9()}
     */
    public boolean newOrderV2Bitfield9NewOrderV2Bitfield9CrossTradeFlag() {
        return ((newOrderV2Bitfield9() >>> 6) & 1L) != 0L;
    }

    /**
     * New Order V 2 Bitfield 9 Drill Thru Protection
     *
     * @return bit 7 of {@link #newOrderV2Bitfield9()}
     */
    public boolean newOrderV2Bitfield9NewOrderV2Bitfield9DrillThruProtection() {
        return ((newOrderV2Bitfield9() >>> 7) & 1L) != 0L;
    }

    private int offsetOfNewOrderV2Bitfield9() {
        return 26 + (hasNewOrderV2Bitfield1() ? 1 : 0) + (hasNewOrderV2Bitfield2() ? 1 : 0) + (hasNewOrderV2Bitfield3() ? 1 : 0) + (hasNewOrderV2Bitfield4() ? 1 : 0) + (hasNewOrderV2Bitfield5() ? 1 : 0) + (hasNewOrderV2Bitfield6() ? 1 : 0) + (hasNewOrderV2Bitfield7() ? 1 : 0) + (hasNewOrderV2Bitfield8() ? 1 : 0);
    }

    /**
     * Gets whether {@link #clearingFirm()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingFirm() {
        return (numberOfNewOrderV2Bitfields() >= 1L) && (hasNewOrderV2Bitfield1() && newOrderV2Bitfield1NewOrderV2Bitfield1ClearingFirm());
    }

    /**
     * Clearing Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasClearingFirm()} says it is not on the wire
     */
    public TextView clearingFirm() {
        if (!hasClearingFirm()) {
            throw new IllegalStateException("Clearing Firm is not on the wire");
        }
        return clearingFirmView.wrap(buffer, offset + offsetOfClearingFirm());
    }

    /**
     * Clearing Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasClearingFirm()} says it is not on the wire
     */
    public long clearingFirmRaw() {
        if (!hasClearingFirm()) {
            throw new IllegalStateException("Clearing Firm is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfClearingFirm()) & 0xFFFFFFFFL);
    }

    private int offsetOfClearingFirm() {
        return 26 + (hasNewOrderV2Bitfield1() ? 1 : 0) + (hasNewOrderV2Bitfield2() ? 1 : 0) + (hasNewOrderV2Bitfield3() ? 1 : 0) + (hasNewOrderV2Bitfield4() ? 1 : 0) + (hasNewOrderV2Bitfield5() ? 1 : 0) + (hasNewOrderV2Bitfield6() ? 1 : 0) + (hasNewOrderV2Bitfield7() ? 1 : 0) + (hasNewOrderV2Bitfield8() ? 1 : 0) + (hasNewOrderV2Bitfield9() ? 1 : 0);
    }

    /**
     * Gets whether {@link #clearingAccount()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingAccount() {
        return (numberOfNewOrderV2Bitfields() >= 1L) && (hasNewOrderV2Bitfield1() && newOrderV2Bitfield1NewOrderV2Bitfield1ClearingAccount());
    }

    /**
     * Clearing Account
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasClearingAccount()} says it is not on the wire
     */
    public TextView clearingAccount() {
        if (!hasClearingAccount()) {
            throw new IllegalStateException("Clearing Account is not on the wire");
        }
        return clearingAccountView.wrap(buffer, offset + offsetOfClearingAccount());
    }

    /**
     * Clearing Account
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasClearingAccount()} says it is not on the wire
     */
    public long clearingAccountRaw() {
        if (!hasClearingAccount()) {
            throw new IllegalStateException("Clearing Account is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfClearingAccount()) & 0xFFFFFFFFL);
    }

    private int offsetOfClearingAccount() {
        return 26 + (hasNewOrderV2Bitfield1() ? 1 : 0) + (hasNewOrderV2Bitfield2() ? 1 : 0) + (hasNewOrderV2Bitfield3() ? 1 : 0) + (hasNewOrderV2Bitfield4() ? 1 : 0) + (hasNewOrderV2Bitfield5() ? 1 : 0) + (hasNewOrderV2Bitfield6() ? 1 : 0) + (hasNewOrderV2Bitfield7() ? 1 : 0) + (hasNewOrderV2Bitfield8() ? 1 : 0) + (hasNewOrderV2Bitfield9() ? 1 : 0) + (hasClearingFirm() ? 4 : 0);
    }

    /**
     * Gets whether {@link #price()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPrice() {
        return (numberOfNewOrderV2Bitfields() >= 1L) && (hasNewOrderV2Bitfield1() && newOrderV2Bitfield1NewOrderV2Bitfield1Price());
    }

    /**
     * Price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     * @throws IllegalStateException when {@link #hasPrice()} says it is not on the wire
     */
    public long price() {
        if (!hasPrice()) {
            throw new IllegalStateException("Price is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfPrice());
    }

    private int offsetOfPrice() {
        return 26 + (hasNewOrderV2Bitfield1() ? 1 : 0) + (hasNewOrderV2Bitfield2() ? 1 : 0) + (hasNewOrderV2Bitfield3() ? 1 : 0) + (hasNewOrderV2Bitfield4() ? 1 : 0) + (hasNewOrderV2Bitfield5() ? 1 : 0) + (hasNewOrderV2Bitfield6() ? 1 : 0) + (hasNewOrderV2Bitfield7() ? 1 : 0) + (hasNewOrderV2Bitfield8() ? 1 : 0) + (hasNewOrderV2Bitfield9() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0);
    }

    /**
     * Gets whether {@link #ordType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrdType() {
        return (numberOfNewOrderV2Bitfields() >= 1L) && (hasNewOrderV2Bitfield1() && newOrderV2Bitfield1NewOrderV2Bitfield1OrdType());
    }

    /**
     * Ord Type
     *
     * @return the value, or null when the protocol declares none for {@link #ordTypeRaw()}
     * @throws IllegalStateException when {@link #hasOrdType()} says it is not on the wire
     */
    public OrdType ordType() {
        return OrdType.get(ordTypeRaw());
    }

    /**
     * Ord Type
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasOrdType()} says it is not on the wire
     */
    public char ordTypeRaw() {
        if (!hasOrdType()) {
            throw new IllegalStateException("Ord Type is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfOrdType()) & 0xFF);
    }

    private int offsetOfOrdType() {
        return 26 + (hasNewOrderV2Bitfield1() ? 1 : 0) + (hasNewOrderV2Bitfield2() ? 1 : 0) + (hasNewOrderV2Bitfield3() ? 1 : 0) + (hasNewOrderV2Bitfield4() ? 1 : 0) + (hasNewOrderV2Bitfield5() ? 1 : 0) + (hasNewOrderV2Bitfield6() ? 1 : 0) + (hasNewOrderV2Bitfield7() ? 1 : 0) + (hasNewOrderV2Bitfield8() ? 1 : 0) + (hasNewOrderV2Bitfield9() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0);
    }

    /**
     * Gets whether {@link #timeInForce()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTimeInForce() {
        return (numberOfNewOrderV2Bitfields() >= 1L) && (hasNewOrderV2Bitfield1() && newOrderV2Bitfield1NewOrderV2Bitfield1TimeInForce());
    }

    /**
     * Time In Force
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     * @throws IllegalStateException when {@link #hasTimeInForce()} says it is not on the wire
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * Time In Force
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasTimeInForce()} says it is not on the wire
     */
    public char timeInForceRaw() {
        if (!hasTimeInForce()) {
            throw new IllegalStateException("Time In Force is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfTimeInForce()) & 0xFF);
    }

    private int offsetOfTimeInForce() {
        return 26 + (hasNewOrderV2Bitfield1() ? 1 : 0) + (hasNewOrderV2Bitfield2() ? 1 : 0) + (hasNewOrderV2Bitfield3() ? 1 : 0) + (hasNewOrderV2Bitfield4() ? 1 : 0) + (hasNewOrderV2Bitfield5() ? 1 : 0) + (hasNewOrderV2Bitfield6() ? 1 : 0) + (hasNewOrderV2Bitfield7() ? 1 : 0) + (hasNewOrderV2Bitfield8() ? 1 : 0) + (hasNewOrderV2Bitfield9() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0);
    }

    /**
     * Gets whether {@link #minQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMinQty() {
        return (numberOfNewOrderV2Bitfields() >= 1L) && (hasNewOrderV2Bitfield1() && newOrderV2Bitfield1NewOrderV2Bitfield1MinQty());
    }

    /**
     * Min Qty
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasMinQty()} says it is not on the wire
     */
    public long minQty() {
        if (!hasMinQty()) {
            throw new IllegalStateException("Min Qty is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfMinQty()) & 0xFFFFFFFFL;
    }

    private int offsetOfMinQty() {
        return 26 + (hasNewOrderV2Bitfield1() ? 1 : 0) + (hasNewOrderV2Bitfield2() ? 1 : 0) + (hasNewOrderV2Bitfield3() ? 1 : 0) + (hasNewOrderV2Bitfield4() ? 1 : 0) + (hasNewOrderV2Bitfield5() ? 1 : 0) + (hasNewOrderV2Bitfield6() ? 1 : 0) + (hasNewOrderV2Bitfield7() ? 1 : 0) + (hasNewOrderV2Bitfield8() ? 1 : 0) + (hasNewOrderV2Bitfield9() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0);
    }

    /**
     * Gets whether {@link #symbolLong()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSymbolLong() {
        return (numberOfNewOrderV2Bitfields() >= 2L) && (hasNewOrderV2Bitfield2() && newOrderV2Bitfield2NewOrderV2Bitfield2Symbol());
    }

    /**
     * Symbol Long
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasSymbolLong()} says it is not on the wire
     */
    public TextView symbolLong() {
        if (!hasSymbolLong()) {
            throw new IllegalStateException("Symbol Long is not on the wire");
        }
        return symbolLongView.wrap(buffer, offset + offsetOfSymbolLong());
    }

    /**
     * Symbol Long
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasSymbolLong()} says it is not on the wire
     */
    public long symbolLongRaw() {
        if (!hasSymbolLong()) {
            throw new IllegalStateException("Symbol Long is not on the wire");
        }
        return Codec.getLongBE(buffer, offset + offsetOfSymbolLong());
    }

    private int offsetOfSymbolLong() {
        return 26 + (hasNewOrderV2Bitfield1() ? 1 : 0) + (hasNewOrderV2Bitfield2() ? 1 : 0) + (hasNewOrderV2Bitfield3() ? 1 : 0) + (hasNewOrderV2Bitfield4() ? 1 : 0) + (hasNewOrderV2Bitfield5() ? 1 : 0) + (hasNewOrderV2Bitfield6() ? 1 : 0) + (hasNewOrderV2Bitfield7() ? 1 : 0) + (hasNewOrderV2Bitfield8() ? 1 : 0) + (hasNewOrderV2Bitfield9() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #idSource()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasIdSource() {
        return (numberOfNewOrderV2Bitfields() >= 2L) && (hasNewOrderV2Bitfield2() && newOrderV2Bitfield2NewOrderV2Bitfield2IdSource());
    }

    /**
     * Id Source
     *
     * @return the character
     * @throws IllegalStateException when {@link #hasIdSource()} says it is not on the wire
     */
    public char idSource() {
        if (!hasIdSource()) {
            throw new IllegalStateException("Id Source is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfIdSource()) & 0xFF);
    }

    private int offsetOfIdSource() {
        return 26 + (hasNewOrderV2Bitfield1() ? 1 : 0) + (hasNewOrderV2Bitfield2() ? 1 : 0) + (hasNewOrderV2Bitfield3() ? 1 : 0) + (hasNewOrderV2Bitfield4() ? 1 : 0) + (hasNewOrderV2Bitfield5() ? 1 : 0) + (hasNewOrderV2Bitfield6() ? 1 : 0) + (hasNewOrderV2Bitfield7() ? 1 : 0) + (hasNewOrderV2Bitfield8() ? 1 : 0) + (hasNewOrderV2Bitfield9() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0);
    }

    /**
     * Gets whether {@link #securityId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSecurityId() {
        return (numberOfNewOrderV2Bitfields() >= 2L) && (hasNewOrderV2Bitfield2() && newOrderV2Bitfield2NewOrderV2Bitfield2SecurityId());
    }

    /**
     * Security Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasSecurityId()} says it is not on the wire
     */
    public TextView securityId() {
        if (!hasSecurityId()) {
            throw new IllegalStateException("Security Id is not on the wire");
        }
        return securityIdView.wrap(buffer, offset + offsetOfSecurityId());
    }

    private int offsetOfSecurityId() {
        return 26 + (hasNewOrderV2Bitfield1() ? 1 : 0) + (hasNewOrderV2Bitfield2() ? 1 : 0) + (hasNewOrderV2Bitfield3() ? 1 : 0) + (hasNewOrderV2Bitfield4() ? 1 : 0) + (hasNewOrderV2Bitfield5() ? 1 : 0) + (hasNewOrderV2Bitfield6() ? 1 : 0) + (hasNewOrderV2Bitfield7() ? 1 : 0) + (hasNewOrderV2Bitfield8() ? 1 : 0) + (hasNewOrderV2Bitfield9() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0);
    }

    /**
     * Gets whether {@link #capacity()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCapacity() {
        return (numberOfNewOrderV2Bitfields() >= 2L) && (hasNewOrderV2Bitfield2() && newOrderV2Bitfield2NewOrderV2Bitfield2Capacity());
    }

    /**
     * Capacity
     *
     * @return the value, or null when the protocol declares none for {@link #capacityRaw()}
     * @throws IllegalStateException when {@link #hasCapacity()} says it is not on the wire
     */
    public Capacity capacity() {
        return Capacity.get(capacityRaw());
    }

    /**
     * Capacity
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasCapacity()} says it is not on the wire
     */
    public char capacityRaw() {
        if (!hasCapacity()) {
            throw new IllegalStateException("Capacity is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfCapacity()) & 0xFF);
    }

    private int offsetOfCapacity() {
        return 26 + (hasNewOrderV2Bitfield1() ? 1 : 0) + (hasNewOrderV2Bitfield2() ? 1 : 0) + (hasNewOrderV2Bitfield3() ? 1 : 0) + (hasNewOrderV2Bitfield4() ? 1 : 0) + (hasNewOrderV2Bitfield5() ? 1 : 0) + (hasNewOrderV2Bitfield6() ? 1 : 0) + (hasNewOrderV2Bitfield7() ? 1 : 0) + (hasNewOrderV2Bitfield8() ? 1 : 0) + (hasNewOrderV2Bitfield9() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0);
    }

    /**
     * Gets whether {@link #account()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAccount() {
        return (numberOfNewOrderV2Bitfields() >= 3L) && (hasNewOrderV2Bitfield3() && newOrderV2Bitfield3NewOrderV2Bitfield3Account());
    }

    /**
     * Account
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasAccount()} says it is not on the wire
     */
    public TextView account() {
        if (!hasAccount()) {
            throw new IllegalStateException("Account is not on the wire");
        }
        return accountView.wrap(buffer, offset + offsetOfAccount());
    }

    private int offsetOfAccount() {
        return 26 + (hasNewOrderV2Bitfield1() ? 1 : 0) + (hasNewOrderV2Bitfield2() ? 1 : 0) + (hasNewOrderV2Bitfield3() ? 1 : 0) + (hasNewOrderV2Bitfield4() ? 1 : 0) + (hasNewOrderV2Bitfield5() ? 1 : 0) + (hasNewOrderV2Bitfield6() ? 1 : 0) + (hasNewOrderV2Bitfield7() ? 1 : 0) + (hasNewOrderV2Bitfield8() ? 1 : 0) + (hasNewOrderV2Bitfield9() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0);
    }

    /**
     * Gets whether {@link #preventMatch()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPreventMatch() {
        return (numberOfNewOrderV2Bitfields() >= 3L) && (hasNewOrderV2Bitfield3() && newOrderV2Bitfield3NewOrderV2Bitfield3PreventMatch());
    }

    /**
     * Prevent Match
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasPreventMatch()} says it is not on the wire
     */
    public TextView preventMatch() {
        if (!hasPreventMatch()) {
            throw new IllegalStateException("Prevent Match is not on the wire");
        }
        return preventMatchView.wrap(buffer, offset + offsetOfPreventMatch());
    }

    /**
     * Prevent Match
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasPreventMatch()} says it is not on the wire
     */
    public long preventMatchRaw() {
        if (!hasPreventMatch()) {
            throw new IllegalStateException("Prevent Match is not on the wire");
        }
        return Codec.getUnsigned3BE(buffer, offset + offsetOfPreventMatch());
    }

    private int offsetOfPreventMatch() {
        return 26 + (hasNewOrderV2Bitfield1() ? 1 : 0) + (hasNewOrderV2Bitfield2() ? 1 : 0) + (hasNewOrderV2Bitfield3() ? 1 : 0) + (hasNewOrderV2Bitfield4() ? 1 : 0) + (hasNewOrderV2Bitfield5() ? 1 : 0) + (hasNewOrderV2Bitfield6() ? 1 : 0) + (hasNewOrderV2Bitfield7() ? 1 : 0) + (hasNewOrderV2Bitfield8() ? 1 : 0) + (hasNewOrderV2Bitfield9() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0);
    }

    /**
     * Gets whether {@link #expireTime()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExpireTime() {
        return (numberOfNewOrderV2Bitfields() >= 3L) && (hasNewOrderV2Bitfield3() && newOrderV2Bitfield3NewOrderV2Bitfield3ExpireTime());
    }

    /**
     * Expire Time
     *
     * @return nanoseconds since the Unix epoch
     * @throws IllegalStateException when {@link #hasExpireTime()} says it is not on the wire
     */
    public long expireTime() {
        if (!hasExpireTime()) {
            throw new IllegalStateException("Expire Time is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfExpireTime());
    }

    private int offsetOfExpireTime() {
        return 26 + (hasNewOrderV2Bitfield1() ? 1 : 0) + (hasNewOrderV2Bitfield2() ? 1 : 0) + (hasNewOrderV2Bitfield3() ? 1 : 0) + (hasNewOrderV2Bitfield4() ? 1 : 0) + (hasNewOrderV2Bitfield5() ? 1 : 0) + (hasNewOrderV2Bitfield6() ? 1 : 0) + (hasNewOrderV2Bitfield7() ? 1 : 0) + (hasNewOrderV2Bitfield8() ? 1 : 0) + (hasNewOrderV2Bitfield9() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0);
    }

    /**
     * Gets whether {@link #riskReset()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRiskReset() {
        return (numberOfNewOrderV2Bitfields() >= 4L) && (hasNewOrderV2Bitfield4() && newOrderV2Bitfield4NewOrderV2Bitfield4RiskReset());
    }

    /**
     * Risk Reset
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasRiskReset()} says it is not on the wire
     */
    public TextView riskReset() {
        if (!hasRiskReset()) {
            throw new IllegalStateException("Risk Reset is not on the wire");
        }
        return riskResetView.wrap(buffer, offset + offsetOfRiskReset());
    }

    /**
     * Risk Reset
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasRiskReset()} says it is not on the wire
     */
    public long riskResetRaw() {
        if (!hasRiskReset()) {
            throw new IllegalStateException("Risk Reset is not on the wire");
        }
        return Codec.getLongBE(buffer, offset + offsetOfRiskReset());
    }

    private int offsetOfRiskReset() {
        return 26 + (hasNewOrderV2Bitfield1() ? 1 : 0) + (hasNewOrderV2Bitfield2() ? 1 : 0) + (hasNewOrderV2Bitfield3() ? 1 : 0) + (hasNewOrderV2Bitfield4() ? 1 : 0) + (hasNewOrderV2Bitfield5() ? 1 : 0) + (hasNewOrderV2Bitfield6() ? 1 : 0) + (hasNewOrderV2Bitfield7() ? 1 : 0) + (hasNewOrderV2Bitfield8() ? 1 : 0) + (hasNewOrderV2Bitfield9() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0);
    }

    /**
     * Gets whether {@link #openClose()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOpenClose() {
        return (numberOfNewOrderV2Bitfields() >= 4L) && (hasNewOrderV2Bitfield4() && newOrderV2Bitfield4NewOrderV2Bitfield4OpenClose());
    }

    /**
     * Open Close
     *
     * @return the value, or null when the protocol declares none for {@link #openCloseRaw()}
     * @throws IllegalStateException when {@link #hasOpenClose()} says it is not on the wire
     */
    public OpenClose openClose() {
        return OpenClose.get(openCloseRaw());
    }

    /**
     * Open Close
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasOpenClose()} says it is not on the wire
     */
    public char openCloseRaw() {
        if (!hasOpenClose()) {
            throw new IllegalStateException("Open Close is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfOpenClose()) & 0xFF);
    }

    private int offsetOfOpenClose() {
        return 26 + (hasNewOrderV2Bitfield1() ? 1 : 0) + (hasNewOrderV2Bitfield2() ? 1 : 0) + (hasNewOrderV2Bitfield3() ? 1 : 0) + (hasNewOrderV2Bitfield4() ? 1 : 0) + (hasNewOrderV2Bitfield5() ? 1 : 0) + (hasNewOrderV2Bitfield6() ? 1 : 0) + (hasNewOrderV2Bitfield7() ? 1 : 0) + (hasNewOrderV2Bitfield8() ? 1 : 0) + (hasNewOrderV2Bitfield9() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasRiskReset() ? 8 : 0);
    }

    /**
     * Gets whether {@link #liquidityProvision()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLiquidityProvision() {
        return (numberOfNewOrderV2Bitfields() >= 4L) && (hasNewOrderV2Bitfield4() && newOrderV2Bitfield4NewOrderV2Bitfield4LiquidityProvision());
    }

    /**
     * Liquidity Provision
     *
     * @return the value, or null when the protocol declares none for {@link #liquidityProvisionRaw()}
     * @throws IllegalStateException when {@link #hasLiquidityProvision()} says it is not on the wire
     */
    public LiquidityProvision liquidityProvision() {
        return LiquidityProvision.get(liquidityProvisionRaw());
    }

    /**
     * Liquidity Provision
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasLiquidityProvision()} says it is not on the wire
     */
    public char liquidityProvisionRaw() {
        if (!hasLiquidityProvision()) {
            throw new IllegalStateException("Liquidity Provision is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfLiquidityProvision()) & 0xFF);
    }

    private int offsetOfLiquidityProvision() {
        return 26 + (hasNewOrderV2Bitfield1() ? 1 : 0) + (hasNewOrderV2Bitfield2() ? 1 : 0) + (hasNewOrderV2Bitfield3() ? 1 : 0) + (hasNewOrderV2Bitfield4() ? 1 : 0) + (hasNewOrderV2Bitfield5() ? 1 : 0) + (hasNewOrderV2Bitfield6() ? 1 : 0) + (hasNewOrderV2Bitfield7() ? 1 : 0) + (hasNewOrderV2Bitfield8() ? 1 : 0) + (hasNewOrderV2Bitfield9() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0);
    }

    /**
     * Gets whether {@link #extExecInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExtExecInst() {
        return (numberOfNewOrderV2Bitfields() >= 5L) && (hasNewOrderV2Bitfield5() && newOrderV2Bitfield5NewOrderV2Bitfield5ExtExecInst());
    }

    /**
     * Ext Exec Inst
     *
     * @return the value, or null when the protocol declares none for {@link #extExecInstRaw()}
     * @throws IllegalStateException when {@link #hasExtExecInst()} says it is not on the wire
     */
    public ExtExecInst extExecInst() {
        return ExtExecInst.get(extExecInstRaw());
    }

    /**
     * Ext Exec Inst
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasExtExecInst()} says it is not on the wire
     */
    public char extExecInstRaw() {
        if (!hasExtExecInst()) {
            throw new IllegalStateException("Ext Exec Inst is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfExtExecInst()) & 0xFF);
    }

    private int offsetOfExtExecInst() {
        return 26 + (hasNewOrderV2Bitfield1() ? 1 : 0) + (hasNewOrderV2Bitfield2() ? 1 : 0) + (hasNewOrderV2Bitfield3() ? 1 : 0) + (hasNewOrderV2Bitfield4() ? 1 : 0) + (hasNewOrderV2Bitfield5() ? 1 : 0) + (hasNewOrderV2Bitfield6() ? 1 : 0) + (hasNewOrderV2Bitfield7() ? 1 : 0) + (hasNewOrderV2Bitfield8() ? 1 : 0) + (hasNewOrderV2Bitfield9() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0) + (hasLiquidityProvision() ? 1 : 0);
    }

    /**
     * Gets whether {@link #clientId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClientId() {
        return (numberOfNewOrderV2Bitfields() >= 5L) && (hasNewOrderV2Bitfield5() && newOrderV2Bitfield5NewOrderV2Bitfield5ClientId());
    }

    /**
     * Client Id
     *
     * @return the value, or null when the protocol declares none for {@link #clientIdRaw()}
     * @throws IllegalStateException when {@link #hasClientId()} says it is not on the wire
     */
    public ClientId clientId() {
        return ClientId.get(clientIdRaw());
    }

    /**
     * Client Id
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasClientId()} says it is not on the wire
     */
    public long clientIdRaw() {
        if (!hasClientId()) {
            throw new IllegalStateException("Client Id is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfClientId()) & 0xFFFFFFFFL;
    }

    private int offsetOfClientId() {
        return 26 + (hasNewOrderV2Bitfield1() ? 1 : 0) + (hasNewOrderV2Bitfield2() ? 1 : 0) + (hasNewOrderV2Bitfield3() ? 1 : 0) + (hasNewOrderV2Bitfield4() ? 1 : 0) + (hasNewOrderV2Bitfield5() ? 1 : 0) + (hasNewOrderV2Bitfield6() ? 1 : 0) + (hasNewOrderV2Bitfield7() ? 1 : 0) + (hasNewOrderV2Bitfield8() ? 1 : 0) + (hasNewOrderV2Bitfield9() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasExtExecInst() ? 1 : 0);
    }

    /**
     * Gets whether {@link #investorId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasInvestorId() {
        return (numberOfNewOrderV2Bitfields() >= 5L) && (hasNewOrderV2Bitfield5() && newOrderV2Bitfield5NewOrderV2Bitfield5InvestorId());
    }

    /**
     * Investor Id
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasInvestorId()} says it is not on the wire
     */
    public long investorId() {
        if (!hasInvestorId()) {
            throw new IllegalStateException("Investor Id is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfInvestorId()) & 0xFFFFFFFFL;
    }

    private int offsetOfInvestorId() {
        return 26 + (hasNewOrderV2Bitfield1() ? 1 : 0) + (hasNewOrderV2Bitfield2() ? 1 : 0) + (hasNewOrderV2Bitfield3() ? 1 : 0) + (hasNewOrderV2Bitfield4() ? 1 : 0) + (hasNewOrderV2Bitfield5() ? 1 : 0) + (hasNewOrderV2Bitfield6() ? 1 : 0) + (hasNewOrderV2Bitfield7() ? 1 : 0) + (hasNewOrderV2Bitfield8() ? 1 : 0) + (hasNewOrderV2Bitfield9() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasExtExecInst() ? 1 : 0) + (hasClientId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #executorId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExecutorId() {
        return (numberOfNewOrderV2Bitfields() >= 5L) && (hasNewOrderV2Bitfield5() && newOrderV2Bitfield5NewOrderV2Bitfield5ExecutorId());
    }

    /**
     * Executor Id
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasExecutorId()} says it is not on the wire
     */
    public long executorId() {
        if (!hasExecutorId()) {
            throw new IllegalStateException("Executor Id is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfExecutorId()) & 0xFFFFFFFFL;
    }

    private int offsetOfExecutorId() {
        return 26 + (hasNewOrderV2Bitfield1() ? 1 : 0) + (hasNewOrderV2Bitfield2() ? 1 : 0) + (hasNewOrderV2Bitfield3() ? 1 : 0) + (hasNewOrderV2Bitfield4() ? 1 : 0) + (hasNewOrderV2Bitfield5() ? 1 : 0) + (hasNewOrderV2Bitfield6() ? 1 : 0) + (hasNewOrderV2Bitfield7() ? 1 : 0) + (hasNewOrderV2Bitfield8() ? 1 : 0) + (hasNewOrderV2Bitfield9() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasExtExecInst() ? 1 : 0) + (hasClientId() ? 4 : 0) + (hasInvestorId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #orderOrigination()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderOrigination() {
        return (numberOfNewOrderV2Bitfields() >= 5L) && (hasNewOrderV2Bitfield5() && newOrderV2Bitfield5NewOrderV2Bitfield5OrderOrigination());
    }

    /**
     * Order Origination
     *
     * @return the value, or null when the protocol declares none for {@link #orderOriginationRaw()}
     * @throws IllegalStateException when {@link #hasOrderOrigination()} says it is not on the wire
     */
    public OrderOrigination orderOrigination() {
        return OrderOrigination.get(orderOriginationRaw());
    }

    /**
     * Order Origination
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasOrderOrigination()} says it is not on the wire
     */
    public char orderOriginationRaw() {
        if (!hasOrderOrigination()) {
            throw new IllegalStateException("Order Origination is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfOrderOrigination()) & 0xFF);
    }

    private int offsetOfOrderOrigination() {
        return 26 + (hasNewOrderV2Bitfield1() ? 1 : 0) + (hasNewOrderV2Bitfield2() ? 1 : 0) + (hasNewOrderV2Bitfield3() ? 1 : 0) + (hasNewOrderV2Bitfield4() ? 1 : 0) + (hasNewOrderV2Bitfield5() ? 1 : 0) + (hasNewOrderV2Bitfield6() ? 1 : 0) + (hasNewOrderV2Bitfield7() ? 1 : 0) + (hasNewOrderV2Bitfield8() ? 1 : 0) + (hasNewOrderV2Bitfield9() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasExtExecInst() ? 1 : 0) + (hasClientId() ? 4 : 0) + (hasInvestorId() ? 4 : 0) + (hasExecutorId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #stopPx()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasStopPx() {
        return (numberOfNewOrderV2Bitfields() >= 6L) && (hasNewOrderV2Bitfield6() && newOrderV2Bitfield6NewOrderV2Bitfield6StopPx());
    }

    /**
     * Stop Px
     *
     * @return the raw integer, the value times ten to the power of STOP_PX_DECIMALS
     * @throws IllegalStateException when {@link #hasStopPx()} says it is not on the wire
     */
    public long stopPx() {
        if (!hasStopPx()) {
            throw new IllegalStateException("Stop Px is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfStopPx());
    }

    private int offsetOfStopPx() {
        return 26 + (hasNewOrderV2Bitfield1() ? 1 : 0) + (hasNewOrderV2Bitfield2() ? 1 : 0) + (hasNewOrderV2Bitfield3() ? 1 : 0) + (hasNewOrderV2Bitfield4() ? 1 : 0) + (hasNewOrderV2Bitfield5() ? 1 : 0) + (hasNewOrderV2Bitfield6() ? 1 : 0) + (hasNewOrderV2Bitfield7() ? 1 : 0) + (hasNewOrderV2Bitfield8() ? 1 : 0) + (hasNewOrderV2Bitfield9() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasExtExecInst() ? 1 : 0) + (hasClientId() ? 4 : 0) + (hasInvestorId() ? 4 : 0) + (hasExecutorId() ? 4 : 0) + (hasOrderOrigination() ? 1 : 0);
    }

    /**
     * Gets whether {@link #auctionId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAuctionId() {
        return (numberOfNewOrderV2Bitfields() >= 6L) && (hasNewOrderV2Bitfield6() && newOrderV2Bitfield6NewOrderV2Bitfield6AuctionId());
    }

    /**
     * Auction Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     * @throws IllegalStateException when {@link #hasAuctionId()} says it is not on the wire
     */
    public long auctionId() {
        if (!hasAuctionId()) {
            throw new IllegalStateException("Auction Id is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfAuctionId());
    }

    private int offsetOfAuctionId() {
        return 26 + (hasNewOrderV2Bitfield1() ? 1 : 0) + (hasNewOrderV2Bitfield2() ? 1 : 0) + (hasNewOrderV2Bitfield3() ? 1 : 0) + (hasNewOrderV2Bitfield4() ? 1 : 0) + (hasNewOrderV2Bitfield5() ? 1 : 0) + (hasNewOrderV2Bitfield6() ? 1 : 0) + (hasNewOrderV2Bitfield7() ? 1 : 0) + (hasNewOrderV2Bitfield8() ? 1 : 0) + (hasNewOrderV2Bitfield9() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasExtExecInst() ? 1 : 0) + (hasClientId() ? 4 : 0) + (hasInvestorId() ? 4 : 0) + (hasExecutorId() ? 4 : 0) + (hasOrderOrigination() ? 1 : 0) + (hasStopPx() ? 8 : 0);
    }

    /**
     * Gets whether {@link #algorithmicIndicator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAlgorithmicIndicator() {
        return (numberOfNewOrderV2Bitfields() >= 7L) && (hasNewOrderV2Bitfield7() && newOrderV2Bitfield7NewOrderV2Bitfield7AlgorithmicIndicator());
    }

    /**
     * Algorithmic Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #algorithmicIndicatorRaw()}
     * @throws IllegalStateException when {@link #hasAlgorithmicIndicator()} says it is not on the wire
     */
    public AlgorithmicIndicator algorithmicIndicator() {
        return AlgorithmicIndicator.get(algorithmicIndicatorRaw());
    }

    /**
     * Algorithmic Indicator
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasAlgorithmicIndicator()} says it is not on the wire
     */
    public char algorithmicIndicatorRaw() {
        if (!hasAlgorithmicIndicator()) {
            throw new IllegalStateException("Algorithmic Indicator is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfAlgorithmicIndicator()) & 0xFF);
    }

    private int offsetOfAlgorithmicIndicator() {
        return 26 + (hasNewOrderV2Bitfield1() ? 1 : 0) + (hasNewOrderV2Bitfield2() ? 1 : 0) + (hasNewOrderV2Bitfield3() ? 1 : 0) + (hasNewOrderV2Bitfield4() ? 1 : 0) + (hasNewOrderV2Bitfield5() ? 1 : 0) + (hasNewOrderV2Bitfield6() ? 1 : 0) + (hasNewOrderV2Bitfield7() ? 1 : 0) + (hasNewOrderV2Bitfield8() ? 1 : 0) + (hasNewOrderV2Bitfield9() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasExtExecInst() ? 1 : 0) + (hasClientId() ? 4 : 0) + (hasInvestorId() ? 4 : 0) + (hasExecutorId() ? 4 : 0) + (hasOrderOrigination() ? 1 : 0) + (hasStopPx() ? 8 : 0) + (hasAuctionId() ? 8 : 0);
    }

    /**
     * Gets whether {@link #customGroupId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCustomGroupId() {
        return (numberOfNewOrderV2Bitfields() >= 7L) && (hasNewOrderV2Bitfield7() && newOrderV2Bitfield7NewOrderV2Bitfield7CustomGroupId());
    }

    /**
     * Custom Group Id
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasCustomGroupId()} says it is not on the wire
     */
    public int customGroupId() {
        if (!hasCustomGroupId()) {
            throw new IllegalStateException("Custom Group Id is not on the wire");
        }
        return Codec.getShortLE(buffer, offset + offsetOfCustomGroupId()) & 0xFFFF;
    }

    private int offsetOfCustomGroupId() {
        return 26 + (hasNewOrderV2Bitfield1() ? 1 : 0) + (hasNewOrderV2Bitfield2() ? 1 : 0) + (hasNewOrderV2Bitfield3() ? 1 : 0) + (hasNewOrderV2Bitfield4() ? 1 : 0) + (hasNewOrderV2Bitfield5() ? 1 : 0) + (hasNewOrderV2Bitfield6() ? 1 : 0) + (hasNewOrderV2Bitfield7() ? 1 : 0) + (hasNewOrderV2Bitfield8() ? 1 : 0) + (hasNewOrderV2Bitfield9() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasExtExecInst() ? 1 : 0) + (hasClientId() ? 4 : 0) + (hasInvestorId() ? 4 : 0) + (hasExecutorId() ? 4 : 0) + (hasOrderOrigination() ? 1 : 0) + (hasStopPx() ? 8 : 0) + (hasAuctionId() ? 8 : 0) + (hasAlgorithmicIndicator() ? 1 : 0);
    }

    /**
     * Gets whether {@link #clientQualifiedRole()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClientQualifiedRole() {
        return (numberOfNewOrderV2Bitfields() >= 7L) && (hasNewOrderV2Bitfield7() && newOrderV2Bitfield7NewOrderV2Bitfield7ClientQualifiedRole());
    }

    /**
     * Client Qualified Role
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasClientQualifiedRole()} says it is not on the wire
     */
    public short clientQualifiedRole() {
        if (!hasClientQualifiedRole()) {
            throw new IllegalStateException("Client Qualified Role is not on the wire");
        }
        return (short) (buffer.getByte(offset + offsetOfClientQualifiedRole()) & 0xFF);
    }

    private int offsetOfClientQualifiedRole() {
        return 26 + (hasNewOrderV2Bitfield1() ? 1 : 0) + (hasNewOrderV2Bitfield2() ? 1 : 0) + (hasNewOrderV2Bitfield3() ? 1 : 0) + (hasNewOrderV2Bitfield4() ? 1 : 0) + (hasNewOrderV2Bitfield5() ? 1 : 0) + (hasNewOrderV2Bitfield6() ? 1 : 0) + (hasNewOrderV2Bitfield7() ? 1 : 0) + (hasNewOrderV2Bitfield8() ? 1 : 0) + (hasNewOrderV2Bitfield9() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasExtExecInst() ? 1 : 0) + (hasClientId() ? 4 : 0) + (hasInvestorId() ? 4 : 0) + (hasExecutorId() ? 4 : 0) + (hasOrderOrigination() ? 1 : 0) + (hasStopPx() ? 8 : 0) + (hasAuctionId() ? 8 : 0) + (hasAlgorithmicIndicator() ? 1 : 0) + (hasCustomGroupId() ? 2 : 0);
    }

    /**
     * Gets whether {@link #investorQualifiedRole()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasInvestorQualifiedRole() {
        return (numberOfNewOrderV2Bitfields() >= 7L) && (hasNewOrderV2Bitfield7() && newOrderV2Bitfield7NewOrderV2Bitfield7InvestorQualifiedRole());
    }

    /**
     * Investor Qualified Role
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasInvestorQualifiedRole()} says it is not on the wire
     */
    public short investorQualifiedRole() {
        if (!hasInvestorQualifiedRole()) {
            throw new IllegalStateException("Investor Qualified Role is not on the wire");
        }
        return (short) (buffer.getByte(offset + offsetOfInvestorQualifiedRole()) & 0xFF);
    }

    private int offsetOfInvestorQualifiedRole() {
        return 26 + (hasNewOrderV2Bitfield1() ? 1 : 0) + (hasNewOrderV2Bitfield2() ? 1 : 0) + (hasNewOrderV2Bitfield3() ? 1 : 0) + (hasNewOrderV2Bitfield4() ? 1 : 0) + (hasNewOrderV2Bitfield5() ? 1 : 0) + (hasNewOrderV2Bitfield6() ? 1 : 0) + (hasNewOrderV2Bitfield7() ? 1 : 0) + (hasNewOrderV2Bitfield8() ? 1 : 0) + (hasNewOrderV2Bitfield9() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasExtExecInst() ? 1 : 0) + (hasClientId() ? 4 : 0) + (hasInvestorId() ? 4 : 0) + (hasExecutorId() ? 4 : 0) + (hasOrderOrigination() ? 1 : 0) + (hasStopPx() ? 8 : 0) + (hasAuctionId() ? 8 : 0) + (hasAlgorithmicIndicator() ? 1 : 0) + (hasCustomGroupId() ? 2 : 0) + (hasClientQualifiedRole() ? 1 : 0);
    }

    /**
     * Gets whether {@link #executorQualifiedRole()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExecutorQualifiedRole() {
        return (numberOfNewOrderV2Bitfields() >= 7L) && (hasNewOrderV2Bitfield7() && newOrderV2Bitfield7NewOrderV2Bitfield7ExecutorQualifiedRole());
    }

    /**
     * Executor Qualified Role
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasExecutorQualifiedRole()} says it is not on the wire
     */
    public short executorQualifiedRole() {
        if (!hasExecutorQualifiedRole()) {
            throw new IllegalStateException("Executor Qualified Role is not on the wire");
        }
        return (short) (buffer.getByte(offset + offsetOfExecutorQualifiedRole()) & 0xFF);
    }

    private int offsetOfExecutorQualifiedRole() {
        return 26 + (hasNewOrderV2Bitfield1() ? 1 : 0) + (hasNewOrderV2Bitfield2() ? 1 : 0) + (hasNewOrderV2Bitfield3() ? 1 : 0) + (hasNewOrderV2Bitfield4() ? 1 : 0) + (hasNewOrderV2Bitfield5() ? 1 : 0) + (hasNewOrderV2Bitfield6() ? 1 : 0) + (hasNewOrderV2Bitfield7() ? 1 : 0) + (hasNewOrderV2Bitfield8() ? 1 : 0) + (hasNewOrderV2Bitfield9() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasExtExecInst() ? 1 : 0) + (hasClientId() ? 4 : 0) + (hasInvestorId() ? 4 : 0) + (hasExecutorId() ? 4 : 0) + (hasOrderOrigination() ? 1 : 0) + (hasStopPx() ? 8 : 0) + (hasAuctionId() ? 8 : 0) + (hasAlgorithmicIndicator() ? 1 : 0) + (hasCustomGroupId() ? 2 : 0) + (hasClientQualifiedRole() ? 1 : 0) + (hasInvestorQualifiedRole() ? 1 : 0);
    }

    /**
     * Gets whether {@link #custOrderHandlingInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCustOrderHandlingInst() {
        return (numberOfNewOrderV2Bitfields() >= 9L) && (hasNewOrderV2Bitfield9() && newOrderV2Bitfield9NewOrderV2Bitfield9CustOrderHandlingInst());
    }

    /**
     * Cust Order Handling Inst
     *
     * @return the value, or null when the protocol declares none for {@link #custOrderHandlingInstRaw()}
     * @throws IllegalStateException when {@link #hasCustOrderHandlingInst()} says it is not on the wire
     */
    public CustOrderHandlingInst custOrderHandlingInst() {
        return CustOrderHandlingInst.get(custOrderHandlingInstRaw());
    }

    /**
     * Cust Order Handling Inst
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasCustOrderHandlingInst()} says it is not on the wire
     */
    public char custOrderHandlingInstRaw() {
        if (!hasCustOrderHandlingInst()) {
            throw new IllegalStateException("Cust Order Handling Inst is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfCustOrderHandlingInst()) & 0xFF);
    }

    private int offsetOfCustOrderHandlingInst() {
        return 26 + (hasNewOrderV2Bitfield1() ? 1 : 0) + (hasNewOrderV2Bitfield2() ? 1 : 0) + (hasNewOrderV2Bitfield3() ? 1 : 0) + (hasNewOrderV2Bitfield4() ? 1 : 0) + (hasNewOrderV2Bitfield5() ? 1 : 0) + (hasNewOrderV2Bitfield6() ? 1 : 0) + (hasNewOrderV2Bitfield7() ? 1 : 0) + (hasNewOrderV2Bitfield8() ? 1 : 0) + (hasNewOrderV2Bitfield9() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasExtExecInst() ? 1 : 0) + (hasClientId() ? 4 : 0) + (hasInvestorId() ? 4 : 0) + (hasExecutorId() ? 4 : 0) + (hasOrderOrigination() ? 1 : 0) + (hasStopPx() ? 8 : 0) + (hasAuctionId() ? 8 : 0) + (hasAlgorithmicIndicator() ? 1 : 0) + (hasCustomGroupId() ? 2 : 0) + (hasClientQualifiedRole() ? 1 : 0) + (hasInvestorQualifiedRole() ? 1 : 0) + (hasExecutorQualifiedRole() ? 1 : 0);
    }

    /**
     * Gets whether {@link #accountType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAccountType() {
        return (numberOfNewOrderV2Bitfields() >= 9L) && (hasNewOrderV2Bitfield9() && newOrderV2Bitfield9NewOrderV2Bitfield9AccountType());
    }

    /**
     * Account Type
     *
     * @return the value, or null when the protocol declares none for {@link #accountTypeRaw()}
     * @throws IllegalStateException when {@link #hasAccountType()} says it is not on the wire
     */
    public AccountType accountType() {
        return AccountType.get(accountTypeRaw());
    }

    /**
     * Account Type
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasAccountType()} says it is not on the wire
     */
    public char accountTypeRaw() {
        if (!hasAccountType()) {
            throw new IllegalStateException("Account Type is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfAccountType()) & 0xFF);
    }

    private int offsetOfAccountType() {
        return 26 + (hasNewOrderV2Bitfield1() ? 1 : 0) + (hasNewOrderV2Bitfield2() ? 1 : 0) + (hasNewOrderV2Bitfield3() ? 1 : 0) + (hasNewOrderV2Bitfield4() ? 1 : 0) + (hasNewOrderV2Bitfield5() ? 1 : 0) + (hasNewOrderV2Bitfield6() ? 1 : 0) + (hasNewOrderV2Bitfield7() ? 1 : 0) + (hasNewOrderV2Bitfield8() ? 1 : 0) + (hasNewOrderV2Bitfield9() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasExtExecInst() ? 1 : 0) + (hasClientId() ? 4 : 0) + (hasInvestorId() ? 4 : 0) + (hasExecutorId() ? 4 : 0) + (hasOrderOrigination() ? 1 : 0) + (hasStopPx() ? 8 : 0) + (hasAuctionId() ? 8 : 0) + (hasAlgorithmicIndicator() ? 1 : 0) + (hasCustomGroupId() ? 2 : 0) + (hasClientQualifiedRole() ? 1 : 0) + (hasInvestorQualifiedRole() ? 1 : 0) + (hasExecutorQualifiedRole() ? 1 : 0) + (hasCustOrderHandlingInst() ? 1 : 0);
    }

    /**
     * Gets whether {@link #drillThruProtection()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasDrillThruProtection() {
        return (numberOfNewOrderV2Bitfields() >= 9L) && (hasNewOrderV2Bitfield9() && newOrderV2Bitfield9NewOrderV2Bitfield9DrillThruProtection());
    }

    /**
     * Drill Thru Protection
     *
     * @return the raw integer, the value times ten to the power of DRILL_THRU_PROTECTION_DECIMALS
     * @throws IllegalStateException when {@link #hasDrillThruProtection()} says it is not on the wire
     */
    public long drillThruProtection() {
        if (!hasDrillThruProtection()) {
            throw new IllegalStateException("Drill Thru Protection is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfDrillThruProtection());
    }

    private int offsetOfDrillThruProtection() {
        return 26 + (hasNewOrderV2Bitfield1() ? 1 : 0) + (hasNewOrderV2Bitfield2() ? 1 : 0) + (hasNewOrderV2Bitfield3() ? 1 : 0) + (hasNewOrderV2Bitfield4() ? 1 : 0) + (hasNewOrderV2Bitfield5() ? 1 : 0) + (hasNewOrderV2Bitfield6() ? 1 : 0) + (hasNewOrderV2Bitfield7() ? 1 : 0) + (hasNewOrderV2Bitfield8() ? 1 : 0) + (hasNewOrderV2Bitfield9() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasExtExecInst() ? 1 : 0) + (hasClientId() ? 4 : 0) + (hasInvestorId() ? 4 : 0) + (hasExecutorId() ? 4 : 0) + (hasOrderOrigination() ? 1 : 0) + (hasStopPx() ? 8 : 0) + (hasAuctionId() ? 8 : 0) + (hasAlgorithmicIndicator() ? 1 : 0) + (hasCustomGroupId() ? 2 : 0) + (hasClientQualifiedRole() ? 1 : 0) + (hasInvestorQualifiedRole() ? 1 : 0) + (hasExecutorQualifiedRole() ? 1 : 0) + (hasCustOrderHandlingInst() ? 1 : 0) + (hasAccountType() ? 1 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clOrdId=").append(clOrdId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", orderQty=").append(orderQty());
        builder.append(", numberOfNewOrderV2Bitfields=").append(numberOfNewOrderV2Bitfields());
        if (hasNewOrderV2Bitfield1()) {
            builder.append(", newOrderV2Bitfield1=").append(newOrderV2Bitfield1());
        }
        if (hasNewOrderV2Bitfield2()) {
            builder.append(", newOrderV2Bitfield2=").append(newOrderV2Bitfield2());
        }
        if (hasNewOrderV2Bitfield3()) {
            builder.append(", newOrderV2Bitfield3=").append(newOrderV2Bitfield3());
        }
        if (hasNewOrderV2Bitfield4()) {
            builder.append(", newOrderV2Bitfield4=").append(newOrderV2Bitfield4());
        }
        if (hasNewOrderV2Bitfield5()) {
            builder.append(", newOrderV2Bitfield5=").append(newOrderV2Bitfield5());
        }
        if (hasNewOrderV2Bitfield6()) {
            builder.append(", newOrderV2Bitfield6=").append(newOrderV2Bitfield6());
        }
        if (hasNewOrderV2Bitfield7()) {
            builder.append(", newOrderV2Bitfield7=").append(newOrderV2Bitfield7());
        }
        if (hasNewOrderV2Bitfield8()) {
            builder.append(", newOrderV2Bitfield8=").append(newOrderV2Bitfield8());
        }
        if (hasNewOrderV2Bitfield9()) {
            builder.append(", newOrderV2Bitfield9=").append(newOrderV2Bitfield9());
        }
        if (hasClearingFirm()) {
            builder.append(", clearingFirm=").append(clearingFirm());
        }
        if (hasClearingAccount()) {
            builder.append(", clearingAccount=").append(clearingAccount());
        }
        if (hasPrice()) {
            builder.append(", price=").append(price());
        }
        if (hasOrdType()) {
            OrdType ordType = ordType();
            if (ordType == null) {
                builder.append(", ordType=").append(ordTypeRaw());
            }
            else {
                builder.append(", ordType=").append(ordType.name());
            }
        }
        if (hasTimeInForce()) {
            TimeInForce timeInForce = timeInForce();
            if (timeInForce == null) {
                builder.append(", timeInForce=").append(timeInForceRaw());
            }
            else {
                builder.append(", timeInForce=").append(timeInForce.name());
            }
        }
        if (hasMinQty()) {
            builder.append(", minQty=").append(minQty());
        }
        if (hasSymbolLong()) {
            builder.append(", symbolLong=").append(symbolLong());
        }
        if (hasIdSource()) {
            builder.append(", idSource=").append(idSource());
        }
        if (hasSecurityId()) {
            builder.append(", securityId=").append(securityId());
        }
        if (hasCapacity()) {
            Capacity capacity = capacity();
            if (capacity == null) {
                builder.append(", capacity=").append(capacityRaw());
            }
            else {
                builder.append(", capacity=").append(capacity.name());
            }
        }
        if (hasAccount()) {
            builder.append(", account=").append(account());
        }
        if (hasPreventMatch()) {
            builder.append(", preventMatch=").append(preventMatch());
        }
        if (hasExpireTime()) {
            builder.append(", expireTime=").append(expireTime());
        }
        if (hasRiskReset()) {
            builder.append(", riskReset=").append(riskReset());
        }
        if (hasOpenClose()) {
            OpenClose openClose = openClose();
            if (openClose == null) {
                builder.append(", openClose=").append(openCloseRaw());
            }
            else {
                builder.append(", openClose=").append(openClose.name());
            }
        }
        if (hasLiquidityProvision()) {
            LiquidityProvision liquidityProvision = liquidityProvision();
            if (liquidityProvision == null) {
                builder.append(", liquidityProvision=").append(liquidityProvisionRaw());
            }
            else {
                builder.append(", liquidityProvision=").append(liquidityProvision.name());
            }
        }
        if (hasExtExecInst()) {
            ExtExecInst extExecInst = extExecInst();
            if (extExecInst == null) {
                builder.append(", extExecInst=").append(extExecInstRaw());
            }
            else {
                builder.append(", extExecInst=").append(extExecInst.name());
            }
        }
        if (hasClientId()) {
            ClientId clientId = clientId();
            if (clientId == null) {
                builder.append(", clientId=").append(clientIdRaw());
            }
            else {
                builder.append(", clientId=").append(clientId.name());
            }
        }
        if (hasInvestorId()) {
            builder.append(", investorId=").append(investorId());
        }
        if (hasExecutorId()) {
            builder.append(", executorId=").append(executorId());
        }
        if (hasOrderOrigination()) {
            OrderOrigination orderOrigination = orderOrigination();
            if (orderOrigination == null) {
                builder.append(", orderOrigination=").append(orderOriginationRaw());
            }
            else {
                builder.append(", orderOrigination=").append(orderOrigination.name());
            }
        }
        if (hasStopPx()) {
            builder.append(", stopPx=").append(stopPx());
        }
        if (hasAuctionId()) {
            builder.append(", auctionId=").append(Long.toUnsignedString(auctionId()));
        }
        if (hasAlgorithmicIndicator()) {
            AlgorithmicIndicator algorithmicIndicator = algorithmicIndicator();
            if (algorithmicIndicator == null) {
                builder.append(", algorithmicIndicator=").append(algorithmicIndicatorRaw());
            }
            else {
                builder.append(", algorithmicIndicator=").append(algorithmicIndicator.name());
            }
        }
        if (hasCustomGroupId()) {
            builder.append(", customGroupId=").append(customGroupId());
        }
        if (hasClientQualifiedRole()) {
            builder.append(", clientQualifiedRole=").append(clientQualifiedRole());
        }
        if (hasInvestorQualifiedRole()) {
            builder.append(", investorQualifiedRole=").append(investorQualifiedRole());
        }
        if (hasExecutorQualifiedRole()) {
            builder.append(", executorQualifiedRole=").append(executorQualifiedRole());
        }
        if (hasCustOrderHandlingInst()) {
            CustOrderHandlingInst custOrderHandlingInst = custOrderHandlingInst();
            if (custOrderHandlingInst == null) {
                builder.append(", custOrderHandlingInst=").append(custOrderHandlingInstRaw());
            }
            else {
                builder.append(", custOrderHandlingInst=").append(custOrderHandlingInst.name());
            }
        }
        if (hasAccountType()) {
            AccountType accountType = accountType();
            if (accountType == null) {
                builder.append(", accountType=").append(accountTypeRaw());
            }
            else {
                builder.append(", accountType=").append(accountType.name());
            }
        }
        if (hasDrillThruProtection()) {
            builder.append(", drillThruProtection=").append(drillThruProtection());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}

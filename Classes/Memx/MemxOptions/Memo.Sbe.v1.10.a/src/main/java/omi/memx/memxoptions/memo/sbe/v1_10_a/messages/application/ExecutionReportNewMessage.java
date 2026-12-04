package omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.memx.memxoptions.memo.sbe.v1_10_a.fields.CancelGroupIdField;
import omi.memx.memxoptions.memo.sbe.v1_10_a.fields.ClordidField;
import omi.memx.memxoptions.memo.sbe.v1_10_a.fields.CumQtyField;
import omi.memx.memxoptions.memo.sbe.v1_10_a.fields.ExecIdField;
import omi.memx.memxoptions.memo.sbe.v1_10_a.fields.ExecInstField;
import omi.memx.memxoptions.memo.sbe.v1_10_a.fields.LeavesQtyField;
import omi.memx.memxoptions.memo.sbe.v1_10_a.fields.ListSeqNoField;
import omi.memx.memxoptions.memo.sbe.v1_10_a.fields.MatchTradePreventionField;
import omi.memx.memxoptions.memo.sbe.v1_10_a.fields.MtpGroupIdField;
import omi.memx.memxoptions.memo.sbe.v1_10_a.fields.OrdStatusField;
import omi.memx.memxoptions.memo.sbe.v1_10_a.fields.OrdTypeField;
import omi.memx.memxoptions.memo.sbe.v1_10_a.fields.OrderIdField;
import omi.memx.memxoptions.memo.sbe.v1_10_a.fields.OrderQtyField;
import omi.memx.memxoptions.memo.sbe.v1_10_a.fields.PositionEffectOptionalField;
import omi.memx.memxoptions.memo.sbe.v1_10_a.fields.PriceOptionalField;
import omi.memx.memxoptions.memo.sbe.v1_10_a.fields.RepriceBehaviorField;
import omi.memx.memxoptions.memo.sbe.v1_10_a.fields.RepriceFrequencyField;
import omi.memx.memxoptions.memo.sbe.v1_10_a.fields.RiskGroupIdField;
import omi.memx.memxoptions.memo.sbe.v1_10_a.fields.SecurityIdField;
import omi.memx.memxoptions.memo.sbe.v1_10_a.fields.SendingTimeField;
import omi.memx.memxoptions.memo.sbe.v1_10_a.fields.SideField;
import omi.memx.memxoptions.memo.sbe.v1_10_a.fields.TimeInForceField;
import omi.memx.memxoptions.memo.sbe.v1_10_a.fields.TradingCapacityField;
import omi.memx.memxoptions.memo.sbe.v1_10_a.fields.TransactTimeField;
import omi.memx.memxoptions.memo.sbe.v1_10_a.structs.PartiesGroups;
import omi.memx.memxoptions.memo.sbe.v1_10_a.types.Field;
import omi.memx.memxoptions.memo.sbe.v1_10_a.types.Message;
import omi.memx.memxoptions.memo.sbe.v1_10_a.types.PrintOptions;

/**
 * Represents the ExecutionReportNewMessage message from the Memo protocol.
 *
 * <p>ExecutionReport_NewMessage</p>
 */
public final class ExecutionReportNewMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = '\u000B';

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 100;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Execution Report New Message";

    /**
     * OrderID as assigned by the exchange.
     */
    private final OrderIdField orderId = new OrderIdField();

    /**
     * Unique identifier of the order as assigned by the client.
     */
    private final ClordidField clordid = new ClordidField();

    /**
     * Unique identifier for a single Quote within the collection. Note the ListSeqNo must be continuous starting with a value of 1 for the quote group.
     */
    private final ListSeqNoField listSeqNo = new ListSeqNoField();

    /**
     * Identifier of execution message as assigned by the exchange. The ExecID can be correlated with the Memoir OrderID value.
     */
    private final ExecIdField execId = new ExecIdField();

    /**
     * The status of the order.
     */
    private final OrdStatusField ordStatus = new OrdStatusField();

    /**
     * The OptionsSecurityID of the tradable options product for the quote. The Underlier for all quotes in the repeating group must match the Underlier of the first quote in the repeating group.
     */
    private final SecurityIdField securityId = new SecurityIdField();

    /**
     * Side of the quote.
     */
    private final SideField side = new SideField();

    /**
     * Quantity ordered. This represents the number of options contracts.
     */
    private final OrderQtyField orderQty = new OrderQtyField();

    /**
     * Type of the order.
     */
    private final OrdTypeField ordType = new OrdTypeField();

    /**
     * Price of the quote. Price per unit of quantity. MEMO for Options - SBE - v1.10 COPYRIGHT MEMX LLC 2025. ALL RIGHTS RESERVED. 13 3.3.5 Long One Sided Quote Group The One Sided Quote repeating group allows for up to 20 one sided quotes in messages. This group is used within the LongOneSidedBulkQuote message. All quotes in a Long One Sided Quote repeating group must be for the same Underlier. The OptionsSecurityID of the first quote in the repeating group identifies the Underlier that is used to validate all of the following quotes in the repeating group. This group is always preceded by RepeatingGroupDimensions field that denotes the length of this group and the number of them expected in the message. Field Offset Length Type Tag Ref Num Req'd Description
     */
    private final PriceOptionalField priceOptional = new PriceOptionalField();

    /**
     * Defines the time during which an order is eligible for execution.
     */
    private final TimeInForceField timeInForce = new TimeInForceField();

    /**
     * Opening or closing a position.
     */
    private final PositionEffectOptionalField positionEffectOptional = new PositionEffectOptionalField();

    /**
     * ExecInstType bit set
     */
    private final ExecInstField execInst = new ExecInstField();

    /**
     * Trading Capacity of allocation
     */
    private final TradingCapacityField tradingCapacity = new TradingCapacityField();

    /**
     * Defines the frequency of a MEMO for Options - SBE - v1.10 COPYRIGHT MEMX LLC 2025. ALL RIGHTS RESERVED. 38 Field Offset Length Type Tag Ref Num Req'd Description reprice. If this tag is not sent then the order will not be repriced.
     */
    private final RepriceFrequencyField repriceFrequency = new RepriceFrequencyField();

    /**
     * Defines the reprice behavior when market is locked or crossed.
     */
    private final RepriceBehaviorField repriceBehavior = new RepriceBehaviorField();

    /**
     * Quantity open for further execution.
     */
    private final LeavesQtyField leavesQty = new LeavesQtyField();

    /**
     * Total quantity (e.g. number of contracts) filled.
     */
    private final CumQtyField cumQty = new CumQtyField();

    /**
     * Time of message transmission always expressed in UTC (Universal Time Coordinated, also known as GMT)
     */
    private final SendingTimeField sendingTime = new SendingTimeField();

    /**
     * The time at which the transaction occurred. UTC timestamp since epoch with nanosecond precision.
     */
    private final TransactTimeField transactTime = new TransactTimeField();

    /**
     * Unique identifier of custom match-trade prevention group.
     */
    private final MtpGroupIdField mtpGroupId = new MtpGroupIdField();

    /**
     * Defines the desired behavior in the event of a wash. The UINT8 Null (0xFF) value disables match trade prevention.
     */
    private final MatchTradePreventionField matchTradePrevention = new MatchTradePreventionField();

    /**
     * Unique identifier of custom cancel group.
     */
    private final CancelGroupIdField cancelGroupId = new CancelGroupIdField();

    /**
     * Unique identifier of a custom risk control set to be applied to this order. The UINT16 Null value (0xFFFF) disables custom risk controls. NoPartyIDs - - RepeatingGroupDimensions 453 Y The dimensions of the Repeating Group. Parties - - Parties Group N/A N The parties associated with the quotes. 5.1.2 ShortTwoSidedBulkQuote The two sided bulk quote message type is used by market makers wishing to electronically submit multiple quotes with similar semantics to the exchange for execution. This messages supports two sided quotes with smaller field sizes for quantities and prices. This message corresponds to FIX message type i. Field Offset Length Type Tag Ref Num Req'd Description SBE Header 0 7 SBE Header N/A Y SBE Header with templateID = 2 MEMO for Options - SBE - v1.10 COPYRIGHT MEMX LLC 2025. ALL RIGHTS RESERVED. 39 Field Offset Length Type Tag Ref Num Req'd Description
     */
    private final RiskGroupIdField riskGroupId = new RiskGroupIdField();

    /**
     * Parties Block
     */
    private final PartiesGroups partiesGroups = new PartiesGroups();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(orderId, clordid, listSeqNo, execId, ordStatus, securityId, side, orderQty, ordType, priceOptional, timeInForce, positionEffectOptional, execInst, tradingCapacity, repriceFrequency, repriceBehavior, leavesQty, cumQty, sendingTime, transactTime, mtpGroupId, matchTradePrevention, cancelGroupId, riskGroupId);

    private byte[] buffer;

    private boolean decoded;

    /**
     * OrderID as assigned by the exchange.
     *
     * @return the OrderId field
     */
    public OrderIdField orderId() {
        return orderId;
    }

    /**
     * Unique identifier of the order as assigned by the client.
     *
     * @return the Clordid field
     */
    public ClordidField clordid() {
        return clordid;
    }

    /**
     * Unique identifier for a single Quote within the collection. Note the ListSeqNo must be continuous starting with a value of 1 for the quote group.
     *
     * @return the ListSeqNo field
     */
    public ListSeqNoField listSeqNo() {
        return listSeqNo;
    }

    /**
     * Identifier of execution message as assigned by the exchange. The ExecID can be correlated with the Memoir OrderID value.
     *
     * @return the ExecId field
     */
    public ExecIdField execId() {
        return execId;
    }

    /**
     * The status of the order.
     *
     * @return the OrdStatus field
     */
    public OrdStatusField ordStatus() {
        return ordStatus;
    }

    /**
     * The OptionsSecurityID of the tradable options product for the quote. The Underlier for all quotes in the repeating group must match the Underlier of the first quote in the repeating group.
     *
     * @return the SecurityId field
     */
    public SecurityIdField securityId() {
        return securityId;
    }

    /**
     * Side of the quote.
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
    }

    /**
     * Quantity ordered. This represents the number of options contracts.
     *
     * @return the OrderQty field
     */
    public OrderQtyField orderQty() {
        return orderQty;
    }

    /**
     * Type of the order.
     *
     * @return the OrdType field
     */
    public OrdTypeField ordType() {
        return ordType;
    }

    /**
     * Price of the quote. Price per unit of quantity. MEMO for Options - SBE - v1.10 COPYRIGHT MEMX LLC 2025. ALL RIGHTS RESERVED. 13 3.3.5 Long One Sided Quote Group The One Sided Quote repeating group allows for up to 20 one sided quotes in messages. This group is used within the LongOneSidedBulkQuote message. All quotes in a Long One Sided Quote repeating group must be for the same Underlier. The OptionsSecurityID of the first quote in the repeating group identifies the Underlier that is used to validate all of the following quotes in the repeating group. This group is always preceded by RepeatingGroupDimensions field that denotes the length of this group and the number of them expected in the message. Field Offset Length Type Tag Ref Num Req'd Description
     *
     * @return the PriceOptional field
     */
    public PriceOptionalField priceOptional() {
        return priceOptional;
    }

    /**
     * Defines the time during which an order is eligible for execution.
     *
     * @return the TimeInForce field
     */
    public TimeInForceField timeInForce() {
        return timeInForce;
    }

    /**
     * Opening or closing a position.
     *
     * @return the PositionEffectOptional field
     */
    public PositionEffectOptionalField positionEffectOptional() {
        return positionEffectOptional;
    }

    /**
     * ExecInstType bit set
     *
     * @return the ExecInst field
     */
    public ExecInstField execInst() {
        return execInst;
    }

    /**
     * Trading Capacity of allocation
     *
     * @return the TradingCapacity field
     */
    public TradingCapacityField tradingCapacity() {
        return tradingCapacity;
    }

    /**
     * Defines the frequency of a MEMO for Options - SBE - v1.10 COPYRIGHT MEMX LLC 2025. ALL RIGHTS RESERVED. 38 Field Offset Length Type Tag Ref Num Req'd Description reprice. If this tag is not sent then the order will not be repriced.
     *
     * @return the RepriceFrequency field
     */
    public RepriceFrequencyField repriceFrequency() {
        return repriceFrequency;
    }

    /**
     * Defines the reprice behavior when market is locked or crossed.
     *
     * @return the RepriceBehavior field
     */
    public RepriceBehaviorField repriceBehavior() {
        return repriceBehavior;
    }

    /**
     * Quantity open for further execution.
     *
     * @return the LeavesQty field
     */
    public LeavesQtyField leavesQty() {
        return leavesQty;
    }

    /**
     * Total quantity (e.g. number of contracts) filled.
     *
     * @return the CumQty field
     */
    public CumQtyField cumQty() {
        return cumQty;
    }

    /**
     * Time of message transmission always expressed in UTC (Universal Time Coordinated, also known as GMT)
     *
     * @return the SendingTime field
     */
    public SendingTimeField sendingTime() {
        return sendingTime;
    }

    /**
     * The time at which the transaction occurred. UTC timestamp since epoch with nanosecond precision.
     *
     * @return the TransactTime field
     */
    public TransactTimeField transactTime() {
        return transactTime;
    }

    /**
     * Unique identifier of custom match-trade prevention group.
     *
     * @return the MtpGroupId field
     */
    public MtpGroupIdField mtpGroupId() {
        return mtpGroupId;
    }

    /**
     * Defines the desired behavior in the event of a wash. The UINT8 Null (0xFF) value disables match trade prevention.
     *
     * @return the MatchTradePrevention field
     */
    public MatchTradePreventionField matchTradePrevention() {
        return matchTradePrevention;
    }

    /**
     * Unique identifier of custom cancel group.
     *
     * @return the CancelGroupId field
     */
    public CancelGroupIdField cancelGroupId() {
        return cancelGroupId;
    }

    /**
     * Unique identifier of a custom risk control set to be applied to this order. The UINT16 Null value (0xFFFF) disables custom risk controls. NoPartyIDs - - RepeatingGroupDimensions 453 Y The dimensions of the Repeating Group. Parties - - Parties Group N/A N The parties associated with the quotes. 5.1.2 ShortTwoSidedBulkQuote The two sided bulk quote message type is used by market makers wishing to electronically submit multiple quotes with similar semantics to the exchange for execution. This messages supports two sided quotes with smaller field sizes for quantities and prices. This message corresponds to FIX message type i. Field Offset Length Type Tag Ref Num Req'd Description SBE Header 0 7 SBE Header N/A Y SBE Header with templateID = 2 MEMO for Options - SBE - v1.10 COPYRIGHT MEMX LLC 2025. ALL RIGHTS RESERVED. 39 Field Offset Length Type Tag Ref Num Req'd Description
     *
     * @return the RiskGroupId field
     */
    public RiskGroupIdField riskGroupId() {
        return riskGroupId;
    }

    /**
     * Parties Block
     *
     * @return the PartiesGroups record
     */
    public PartiesGroups partiesGroups() {
        return partiesGroups;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + partiesGroups.byteLength() - PartiesGroups.MINIMUM_BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
        return new int[0];
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.ofNullable(sendingTime.value());
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        clear();
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < MINIMUM_BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!orderId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderIdField.BYTE_LENGTH;
        if (!clordid.parse(data, cursor)) {
            return false;
        }
        cursor += ClordidField.BYTE_LENGTH;
        if (!listSeqNo.parse(data, cursor)) {
            return false;
        }
        cursor += ListSeqNoField.BYTE_LENGTH;
        if (!execId.parse(data, cursor)) {
            return false;
        }
        cursor += ExecIdField.BYTE_LENGTH;
        if (!ordStatus.parse(data, cursor)) {
            return false;
        }
        cursor += OrdStatusField.BYTE_LENGTH;
        if (!securityId.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityIdField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!orderQty.parse(data, cursor)) {
            return false;
        }
        cursor += OrderQtyField.BYTE_LENGTH;
        if (!ordType.parse(data, cursor)) {
            return false;
        }
        cursor += OrdTypeField.BYTE_LENGTH;
        if (!priceOptional.parse(data, cursor)) {
            return false;
        }
        cursor += PriceOptionalField.BYTE_LENGTH;
        if (!timeInForce.parse(data, cursor)) {
            return false;
        }
        cursor += TimeInForceField.BYTE_LENGTH;
        if (!positionEffectOptional.parse(data, cursor)) {
            return false;
        }
        cursor += PositionEffectOptionalField.BYTE_LENGTH;
        if (!execInst.parse(data, cursor)) {
            return false;
        }
        cursor += ExecInstField.BYTE_LENGTH;
        if (!tradingCapacity.parse(data, cursor)) {
            return false;
        }
        cursor += TradingCapacityField.BYTE_LENGTH;
        if (!repriceFrequency.parse(data, cursor)) {
            return false;
        }
        cursor += RepriceFrequencyField.BYTE_LENGTH;
        if (!repriceBehavior.parse(data, cursor)) {
            return false;
        }
        cursor += RepriceBehaviorField.BYTE_LENGTH;
        if (!leavesQty.parse(data, cursor)) {
            return false;
        }
        cursor += LeavesQtyField.BYTE_LENGTH;
        if (!cumQty.parse(data, cursor)) {
            return false;
        }
        cursor += CumQtyField.BYTE_LENGTH;
        if (!sendingTime.parse(data, cursor)) {
            return false;
        }
        cursor += SendingTimeField.BYTE_LENGTH;
        if (!transactTime.parse(data, cursor)) {
            return false;
        }
        cursor += TransactTimeField.BYTE_LENGTH;
        if (!mtpGroupId.parse(data, cursor)) {
            return false;
        }
        cursor += MtpGroupIdField.BYTE_LENGTH;
        if (!matchTradePrevention.parse(data, cursor)) {
            return false;
        }
        cursor += MatchTradePreventionField.BYTE_LENGTH;
        if (!cancelGroupId.parse(data, cursor)) {
            return false;
        }
        cursor += CancelGroupIdField.BYTE_LENGTH;
        if (!riskGroupId.parse(data, cursor)) {
            return false;
        }
        cursor += RiskGroupIdField.BYTE_LENGTH;
        if (!partiesGroups.parseFrom(data, cursor, end)) {
            return false;
        }
        cursor += partiesGroups.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        cursor = orderId.encode(data, cursor);
        cursor = clordid.encode(data, cursor);
        cursor = listSeqNo.encode(data, cursor);
        cursor = execId.encode(data, cursor);
        cursor = ordStatus.encode(data, cursor);
        cursor = securityId.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = orderQty.encode(data, cursor);
        cursor = ordType.encode(data, cursor);
        cursor = priceOptional.encode(data, cursor);
        cursor = timeInForce.encode(data, cursor);
        cursor = positionEffectOptional.encode(data, cursor);
        cursor = execInst.encode(data, cursor);
        cursor = tradingCapacity.encode(data, cursor);
        cursor = repriceFrequency.encode(data, cursor);
        cursor = repriceBehavior.encode(data, cursor);
        cursor = leavesQty.encode(data, cursor);
        cursor = cumQty.encode(data, cursor);
        cursor = sendingTime.encode(data, cursor);
        cursor = transactTime.encode(data, cursor);
        cursor = mtpGroupId.encode(data, cursor);
        cursor = matchTradePrevention.encode(data, cursor);
        cursor = cancelGroupId.encode(data, cursor);
        cursor = riskGroupId.encode(data, cursor);
        cursor = partiesGroups.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[byteLength()];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        partiesGroups.clear();
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        return partiesGroups.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        if (!partiesGroups.isValid()) {
            return false;
        }
        return isRecognized();
    }

    /**
     * Returns a copy of the bytes this message was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the message bytes, or empty when no decode has been attempted
     */
    @Override
    public Optional<byte[]> raw() {
        if (buffer == null) {
            return Optional.empty();
        }
        return Optional.of(buffer.clone());
    }

    @Override
    public Optional<Field> failedAt() {
        if (buffer == null || decoded) {
            return Optional.empty();
        }
        if (!orderId.isDecoded()) {
            return Optional.of(orderId);
        }
        if (!clordid.isDecoded()) {
            return Optional.of(clordid);
        }
        if (!listSeqNo.isDecoded()) {
            return Optional.of(listSeqNo);
        }
        if (!execId.isDecoded()) {
            return Optional.of(execId);
        }
        if (!ordStatus.isDecoded()) {
            return Optional.of(ordStatus);
        }
        if (!securityId.isDecoded()) {
            return Optional.of(securityId);
        }
        if (!side.isDecoded()) {
            return Optional.of(side);
        }
        if (!orderQty.isDecoded()) {
            return Optional.of(orderQty);
        }
        if (!ordType.isDecoded()) {
            return Optional.of(ordType);
        }
        if (!priceOptional.isDecoded()) {
            return Optional.of(priceOptional);
        }
        if (!timeInForce.isDecoded()) {
            return Optional.of(timeInForce);
        }
        if (!positionEffectOptional.isDecoded()) {
            return Optional.of(positionEffectOptional);
        }
        if (!execInst.isDecoded()) {
            return Optional.of(execInst);
        }
        if (!tradingCapacity.isDecoded()) {
            return Optional.of(tradingCapacity);
        }
        if (!repriceFrequency.isDecoded()) {
            return Optional.of(repriceFrequency);
        }
        if (!repriceBehavior.isDecoded()) {
            return Optional.of(repriceBehavior);
        }
        if (!leavesQty.isDecoded()) {
            return Optional.of(leavesQty);
        }
        if (!cumQty.isDecoded()) {
            return Optional.of(cumQty);
        }
        if (!sendingTime.isDecoded()) {
            return Optional.of(sendingTime);
        }
        if (!transactTime.isDecoded()) {
            return Optional.of(transactTime);
        }
        if (!mtpGroupId.isDecoded()) {
            return Optional.of(mtpGroupId);
        }
        if (!matchTradePrevention.isDecoded()) {
            return Optional.of(matchTradePrevention);
        }
        if (!cancelGroupId.isDecoded()) {
            return Optional.of(cancelGroupId);
        }
        if (!riskGroupId.isDecoded()) {
            return Optional.of(riskGroupId);
        }
        if (!partiesGroups.isDecoded()) {
            return partiesGroups.failedAt();
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return switch (name) {
            case "OrderId" -> Optional.of(orderId);
            case "Clordid" -> Optional.of(clordid);
            case "ListSeqNo" -> Optional.of(listSeqNo);
            case "ExecId" -> Optional.of(execId);
            case "OrdStatus" -> Optional.of(ordStatus);
            case "SecurityId" -> Optional.of(securityId);
            case "Side" -> Optional.of(side);
            case "OrderQty" -> Optional.of(orderQty);
            case "OrdType" -> Optional.of(ordType);
            case "PriceOptional" -> Optional.of(priceOptional);
            case "TimeInForce" -> Optional.of(timeInForce);
            case "PositionEffectOptional" -> Optional.of(positionEffectOptional);
            case "ExecInst" -> Optional.of(execInst);
            case "TradingCapacity" -> Optional.of(tradingCapacity);
            case "RepriceFrequency" -> Optional.of(repriceFrequency);
            case "RepriceBehavior" -> Optional.of(repriceBehavior);
            case "LeavesQty" -> Optional.of(leavesQty);
            case "CumQty" -> Optional.of(cumQty);
            case "SendingTime" -> Optional.of(sendingTime);
            case "TransactTime" -> Optional.of(transactTime);
            case "MtpGroupId" -> Optional.of(mtpGroupId);
            case "MatchTradePrevention" -> Optional.of(matchTradePrevention);
            case "CancelGroupId" -> Optional.of(cancelGroupId);
            case "RiskGroupId" -> Optional.of(riskGroupId);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ExecutionReportNewMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(partiesGroups.diffFields(message.partiesGroups));
        return changed;
    }

    @Override
    public String toFormattedString(PrintOptions options) {
        StringBuilder builder = new StringBuilder();
        toFormattedString(builder, options);
        return builder.toString();
    }

    /**
     * Appends this message's formatted representation.
     *
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line. Repeating groups follow the fields.</p>
     *
     * @param builder the destination
     * @param options the display options
     */
    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        if (options.identifier()) {
            builder.append(NAME);
            return;
        }

        if (options.compact()) {
            builder.append(NAME).append(" { ");
            for (int index = 0; index < fields.size(); index++) {
                if (index > 0) {
                    builder.append(", ");
                }
                fields.get(index).toFormattedString(builder, options);
            }
            builder.append(", ");
            partiesGroups.toFormattedString(builder, options);
            builder.append(" }");
            return;
        }

        builder.append(options.prefix()).append(NAME).append(System.lineSeparator());
        PrintOptions nested = options.nested();
        for (Field field : fields) {
            builder.append(nested.prefix());
            field.toFormattedString(builder, nested);
            builder.append(System.lineSeparator());
        }
        partiesGroups.toFormattedString(builder, nested);
    }

    @Override
    public String toString() {
        return toFormattedString(PrintOptions.DEFAULT);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExecutionReportNewMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && partiesGroups.equals(message.partiesGroups);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, partiesGroups);
    }
}

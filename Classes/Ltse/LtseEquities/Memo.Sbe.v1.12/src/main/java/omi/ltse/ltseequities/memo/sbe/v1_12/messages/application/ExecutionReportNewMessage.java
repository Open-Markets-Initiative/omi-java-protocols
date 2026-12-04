package omi.ltse.ltseequities.memo.sbe.v1_12.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.ltse.ltseequities.memo.sbe.v1_12.fields.CancelGroupIdField;
import omi.ltse.ltseequities.memo.sbe.v1_12.fields.ClordidField;
import omi.ltse.ltseequities.memo.sbe.v1_12.fields.CumQtyField;
import omi.ltse.ltseequities.memo.sbe.v1_12.fields.CustOrderCapacityField;
import omi.ltse.ltseequities.memo.sbe.v1_12.fields.DisplayMethodField;
import omi.ltse.ltseequities.memo.sbe.v1_12.fields.DisplayMinIncrField;
import omi.ltse.ltseequities.memo.sbe.v1_12.fields.DisplayQtyField;
import omi.ltse.ltseequities.memo.sbe.v1_12.fields.ExecIdField;
import omi.ltse.ltseequities.memo.sbe.v1_12.fields.ExecInstField;
import omi.ltse.ltseequities.memo.sbe.v1_12.fields.ExpireTimeField;
import omi.ltse.ltseequities.memo.sbe.v1_12.fields.LeavesQtyField;
import omi.ltse.ltseequities.memo.sbe.v1_12.fields.LinkIdOptionalField;
import omi.ltse.ltseequities.memo.sbe.v1_12.fields.LocateBrokerOptionalField;
import omi.ltse.ltseequities.memo.sbe.v1_12.fields.LocateReqdField;
import omi.ltse.ltseequities.memo.sbe.v1_12.fields.MinQtyField;
import omi.ltse.ltseequities.memo.sbe.v1_12.fields.MpidOptionalField;
import omi.ltse.ltseequities.memo.sbe.v1_12.fields.OrdStatusField;
import omi.ltse.ltseequities.memo.sbe.v1_12.fields.OrdTypeField;
import omi.ltse.ltseequities.memo.sbe.v1_12.fields.OrderCapacityField;
import omi.ltse.ltseequities.memo.sbe.v1_12.fields.OrderIdField;
import omi.ltse.ltseequities.memo.sbe.v1_12.fields.OrderQtyField;
import omi.ltse.ltseequities.memo.sbe.v1_12.fields.PegOffsetValueField;
import omi.ltse.ltseequities.memo.sbe.v1_12.fields.PegPriceTypeField;
import omi.ltse.ltseequities.memo.sbe.v1_12.fields.PriceField;
import omi.ltse.ltseequities.memo.sbe.v1_12.fields.RepriceBehaviorField;
import omi.ltse.ltseequities.memo.sbe.v1_12.fields.RepriceFrequencyField;
import omi.ltse.ltseequities.memo.sbe.v1_12.fields.ReserveReplenishTimingField;
import omi.ltse.ltseequities.memo.sbe.v1_12.fields.RiskGroupIdField;
import omi.ltse.ltseequities.memo.sbe.v1_12.fields.SelfTradePreventionField;
import omi.ltse.ltseequities.memo.sbe.v1_12.fields.SendingTimeField;
import omi.ltse.ltseequities.memo.sbe.v1_12.fields.SideField;
import omi.ltse.ltseequities.memo.sbe.v1_12.fields.StpGroupIdField;
import omi.ltse.ltseequities.memo.sbe.v1_12.fields.SymbolField;
import omi.ltse.ltseequities.memo.sbe.v1_12.fields.SymbolSfxField;
import omi.ltse.ltseequities.memo.sbe.v1_12.fields.TimeInForceField;
import omi.ltse.ltseequities.memo.sbe.v1_12.fields.TransactTimeField;
import omi.ltse.ltseequities.memo.sbe.v1_12.types.Field;
import omi.ltse.ltseequities.memo.sbe.v1_12.types.Message;
import omi.ltse.ltseequities.memo.sbe.v1_12.types.PrintOptions;

/**
 * Represents the ExecutionReportNewMessage message from the Memo protocol.
 *
 * <p>ExecutionReport_NewMessage</p>
 */
public final class ExecutionReportNewMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = '\u0006';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 141;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Execution Report New Message";

    /**
     * SendingTime
     */
    private final SendingTimeField sendingTime = new SendingTimeField();

    /**
     * OrderID
     */
    private final OrderIdField orderId = new OrderIdField();

    /**
     * ClOrdID
     */
    private final ClordidField clordid = new ClordidField();

    /**
     * ExecID
     */
    private final ExecIdField execId = new ExecIdField();

    /**
     * MPID
     */
    private final MpidOptionalField mpidOptional = new MpidOptionalField();

    /**
     * OrdStatus
     */
    private final OrdStatusField ordStatus = new OrdStatusField();

    /**
     * Symbol
     */
    private final SymbolField symbol = new SymbolField();

    /**
     * SymbolSfx
     */
    private final SymbolSfxField symbolSfx = new SymbolSfxField();

    /**
     * Side
     */
    private final SideField side = new SideField();

    /**
     * OrdType
     */
    private final OrdTypeField ordType = new OrdTypeField();

    /**
     * OrderQty
     */
    private final OrderQtyField orderQty = new OrderQtyField();

    /**
     * Price
     */
    private final PriceField price = new PriceField();

    /**
     * TimeInForce
     */
    private final TimeInForceField timeInForce = new TimeInForceField();

    /**
     * OrderCapacity
     */
    private final OrderCapacityField orderCapacity = new OrderCapacityField();

    /**
     * CustOrderCapacity
     */
    private final CustOrderCapacityField custOrderCapacity = new CustOrderCapacityField();

    /**
     * ExecInstType bit set
     */
    private final ExecInstField execInst = new ExecInstField();

    /**
     * PegOffsetValue
     */
    private final PegOffsetValueField pegOffsetValue = new PegOffsetValueField();

    /**
     * PegPriceType
     */
    private final PegPriceTypeField pegPriceType = new PegPriceTypeField();

    /**
     * ExpireTime
     */
    private final ExpireTimeField expireTime = new ExpireTimeField();

    /**
     * MinQty
     */
    private final MinQtyField minQty = new MinQtyField();

    /**
     * DisplayQty
     */
    private final DisplayQtyField displayQty = new DisplayQtyField();

    /**
     * DisplayMethod
     */
    private final DisplayMethodField displayMethod = new DisplayMethodField();

    /**
     * ReserveReplenishTiming
     */
    private final ReserveReplenishTimingField reserveReplenishTiming = new ReserveReplenishTimingField();

    /**
     * DisplayMinIncr
     */
    private final DisplayMinIncrField displayMinIncr = new DisplayMinIncrField();

    /**
     * LocateReqd
     */
    private final LocateReqdField locateReqd = new LocateReqdField();

    /**
     * RepriceFrequency
     */
    private final RepriceFrequencyField repriceFrequency = new RepriceFrequencyField();

    /**
     * RepriceBehavior
     */
    private final RepriceBehaviorField repriceBehavior = new RepriceBehaviorField();

    /**
     * CancelGroupId
     */
    private final CancelGroupIdField cancelGroupId = new CancelGroupIdField();

    /**
     * StpGroupId
     */
    private final StpGroupIdField stpGroupId = new StpGroupIdField();

    /**
     * SelfTradePrevention
     */
    private final SelfTradePreventionField selfTradePrevention = new SelfTradePreventionField();

    /**
     * RiskGroupId
     */
    private final RiskGroupIdField riskGroupId = new RiskGroupIdField();

    /**
     * LeavesQty
     */
    private final LeavesQtyField leavesQty = new LeavesQtyField();

    /**
     * CumQty
     */
    private final CumQtyField cumQty = new CumQtyField();

    /**
     * TransactTime
     */
    private final TransactTimeField transactTime = new TransactTimeField();

    /**
     * LnkId
     */
    private final LinkIdOptionalField linkIdOptional = new LinkIdOptionalField();

    /**
     * LocateBroker
     */
    private final LocateBrokerOptionalField locateBrokerOptional = new LocateBrokerOptionalField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(sendingTime, orderId, clordid, execId, mpidOptional, ordStatus, symbol, symbolSfx, side, ordType, orderQty, price, timeInForce, orderCapacity, custOrderCapacity, execInst, pegOffsetValue, pegPriceType, expireTime, minQty, displayQty, displayMethod, reserveReplenishTiming, displayMinIncr, locateReqd, repriceFrequency, repriceBehavior, cancelGroupId, stpGroupId, selfTradePrevention, riskGroupId, leavesQty, cumQty, transactTime, linkIdOptional, locateBrokerOptional);

    private byte[] buffer;

    private boolean decoded;

    /**
     * SendingTime
     *
     * @return the SendingTime field
     */
    public SendingTimeField sendingTime() {
        return sendingTime;
    }

    /**
     * OrderID
     *
     * @return the OrderId field
     */
    public OrderIdField orderId() {
        return orderId;
    }

    /**
     * ClOrdID
     *
     * @return the Clordid field
     */
    public ClordidField clordid() {
        return clordid;
    }

    /**
     * ExecID
     *
     * @return the ExecId field
     */
    public ExecIdField execId() {
        return execId;
    }

    /**
     * MPID
     *
     * @return the MpidOptional field
     */
    public MpidOptionalField mpidOptional() {
        return mpidOptional;
    }

    /**
     * OrdStatus
     *
     * @return the OrdStatus field
     */
    public OrdStatusField ordStatus() {
        return ordStatus;
    }

    /**
     * Symbol
     *
     * @return the Symbol field
     */
    public SymbolField symbol() {
        return symbol;
    }

    /**
     * SymbolSfx
     *
     * @return the SymbolSfx field
     */
    public SymbolSfxField symbolSfx() {
        return symbolSfx;
    }

    /**
     * Side
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
    }

    /**
     * OrdType
     *
     * @return the OrdType field
     */
    public OrdTypeField ordType() {
        return ordType;
    }

    /**
     * OrderQty
     *
     * @return the OrderQty field
     */
    public OrderQtyField orderQty() {
        return orderQty;
    }

    /**
     * Price
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * TimeInForce
     *
     * @return the TimeInForce field
     */
    public TimeInForceField timeInForce() {
        return timeInForce;
    }

    /**
     * OrderCapacity
     *
     * @return the OrderCapacity field
     */
    public OrderCapacityField orderCapacity() {
        return orderCapacity;
    }

    /**
     * CustOrderCapacity
     *
     * @return the CustOrderCapacity field
     */
    public CustOrderCapacityField custOrderCapacity() {
        return custOrderCapacity;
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
     * PegOffsetValue
     *
     * @return the PegOffsetValue field
     */
    public PegOffsetValueField pegOffsetValue() {
        return pegOffsetValue;
    }

    /**
     * PegPriceType
     *
     * @return the PegPriceType field
     */
    public PegPriceTypeField pegPriceType() {
        return pegPriceType;
    }

    /**
     * ExpireTime
     *
     * @return the ExpireTime field
     */
    public ExpireTimeField expireTime() {
        return expireTime;
    }

    /**
     * MinQty
     *
     * @return the MinQty field
     */
    public MinQtyField minQty() {
        return minQty;
    }

    /**
     * DisplayQty
     *
     * @return the DisplayQty field
     */
    public DisplayQtyField displayQty() {
        return displayQty;
    }

    /**
     * DisplayMethod
     *
     * @return the DisplayMethod field
     */
    public DisplayMethodField displayMethod() {
        return displayMethod;
    }

    /**
     * ReserveReplenishTiming
     *
     * @return the ReserveReplenishTiming field
     */
    public ReserveReplenishTimingField reserveReplenishTiming() {
        return reserveReplenishTiming;
    }

    /**
     * DisplayMinIncr
     *
     * @return the DisplayMinIncr field
     */
    public DisplayMinIncrField displayMinIncr() {
        return displayMinIncr;
    }

    /**
     * LocateReqd
     *
     * @return the LocateReqd field
     */
    public LocateReqdField locateReqd() {
        return locateReqd;
    }

    /**
     * RepriceFrequency
     *
     * @return the RepriceFrequency field
     */
    public RepriceFrequencyField repriceFrequency() {
        return repriceFrequency;
    }

    /**
     * RepriceBehavior
     *
     * @return the RepriceBehavior field
     */
    public RepriceBehaviorField repriceBehavior() {
        return repriceBehavior;
    }

    /**
     * CancelGroupId
     *
     * @return the CancelGroupId field
     */
    public CancelGroupIdField cancelGroupId() {
        return cancelGroupId;
    }

    /**
     * StpGroupId
     *
     * @return the StpGroupId field
     */
    public StpGroupIdField stpGroupId() {
        return stpGroupId;
    }

    /**
     * SelfTradePrevention
     *
     * @return the SelfTradePrevention field
     */
    public SelfTradePreventionField selfTradePrevention() {
        return selfTradePrevention;
    }

    /**
     * RiskGroupId
     *
     * @return the RiskGroupId field
     */
    public RiskGroupIdField riskGroupId() {
        return riskGroupId;
    }

    /**
     * LeavesQty
     *
     * @return the LeavesQty field
     */
    public LeavesQtyField leavesQty() {
        return leavesQty;
    }

    /**
     * CumQty
     *
     * @return the CumQty field
     */
    public CumQtyField cumQty() {
        return cumQty;
    }

    /**
     * TransactTime
     *
     * @return the TransactTime field
     */
    public TransactTimeField transactTime() {
        return transactTime;
    }

    /**
     * LnkId
     *
     * @return the LinkIdOptional field
     */
    public LinkIdOptionalField linkIdOptional() {
        return linkIdOptional;
    }

    /**
     * LocateBroker
     *
     * @return the LocateBrokerOptional field
     */
    public LocateBrokerOptionalField locateBrokerOptional() {
        return locateBrokerOptional;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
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

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!sendingTime.parse(data, cursor)) {
            return false;
        }
        cursor += SendingTimeField.BYTE_LENGTH;
        if (!orderId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderIdField.BYTE_LENGTH;
        if (!clordid.parse(data, cursor)) {
            return false;
        }
        cursor += ClordidField.BYTE_LENGTH;
        if (!execId.parse(data, cursor)) {
            return false;
        }
        cursor += ExecIdField.BYTE_LENGTH;
        if (!mpidOptional.parse(data, cursor)) {
            return false;
        }
        cursor += MpidOptionalField.BYTE_LENGTH;
        if (!ordStatus.parse(data, cursor)) {
            return false;
        }
        cursor += OrdStatusField.BYTE_LENGTH;
        if (!symbol.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolField.BYTE_LENGTH;
        if (!symbolSfx.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolSfxField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!ordType.parse(data, cursor)) {
            return false;
        }
        cursor += OrdTypeField.BYTE_LENGTH;
        if (!orderQty.parse(data, cursor)) {
            return false;
        }
        cursor += OrderQtyField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!timeInForce.parse(data, cursor)) {
            return false;
        }
        cursor += TimeInForceField.BYTE_LENGTH;
        if (!orderCapacity.parse(data, cursor)) {
            return false;
        }
        cursor += OrderCapacityField.BYTE_LENGTH;
        if (!custOrderCapacity.parse(data, cursor)) {
            return false;
        }
        cursor += CustOrderCapacityField.BYTE_LENGTH;
        if (!execInst.parse(data, cursor)) {
            return false;
        }
        cursor += ExecInstField.BYTE_LENGTH;
        if (!pegOffsetValue.parse(data, cursor)) {
            return false;
        }
        cursor += PegOffsetValueField.BYTE_LENGTH;
        if (!pegPriceType.parse(data, cursor)) {
            return false;
        }
        cursor += PegPriceTypeField.BYTE_LENGTH;
        if (!expireTime.parse(data, cursor)) {
            return false;
        }
        cursor += ExpireTimeField.BYTE_LENGTH;
        if (!minQty.parse(data, cursor)) {
            return false;
        }
        cursor += MinQtyField.BYTE_LENGTH;
        if (!displayQty.parse(data, cursor)) {
            return false;
        }
        cursor += DisplayQtyField.BYTE_LENGTH;
        if (!displayMethod.parse(data, cursor)) {
            return false;
        }
        cursor += DisplayMethodField.BYTE_LENGTH;
        if (!reserveReplenishTiming.parse(data, cursor)) {
            return false;
        }
        cursor += ReserveReplenishTimingField.BYTE_LENGTH;
        if (!displayMinIncr.parse(data, cursor)) {
            return false;
        }
        cursor += DisplayMinIncrField.BYTE_LENGTH;
        if (!locateReqd.parse(data, cursor)) {
            return false;
        }
        cursor += LocateReqdField.BYTE_LENGTH;
        if (!repriceFrequency.parse(data, cursor)) {
            return false;
        }
        cursor += RepriceFrequencyField.BYTE_LENGTH;
        if (!repriceBehavior.parse(data, cursor)) {
            return false;
        }
        cursor += RepriceBehaviorField.BYTE_LENGTH;
        if (!cancelGroupId.parse(data, cursor)) {
            return false;
        }
        cursor += CancelGroupIdField.BYTE_LENGTH;
        if (!stpGroupId.parse(data, cursor)) {
            return false;
        }
        cursor += StpGroupIdField.BYTE_LENGTH;
        if (!selfTradePrevention.parse(data, cursor)) {
            return false;
        }
        cursor += SelfTradePreventionField.BYTE_LENGTH;
        if (!riskGroupId.parse(data, cursor)) {
            return false;
        }
        cursor += RiskGroupIdField.BYTE_LENGTH;
        if (!leavesQty.parse(data, cursor)) {
            return false;
        }
        cursor += LeavesQtyField.BYTE_LENGTH;
        if (!cumQty.parse(data, cursor)) {
            return false;
        }
        cursor += CumQtyField.BYTE_LENGTH;
        if (!transactTime.parse(data, cursor)) {
            return false;
        }
        cursor += TransactTimeField.BYTE_LENGTH;
        if (!linkIdOptional.parse(data, cursor)) {
            return false;
        }
        cursor += LinkIdOptionalField.BYTE_LENGTH;
        return locateBrokerOptional.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = sendingTime.encode(data, cursor);
        cursor = orderId.encode(data, cursor);
        cursor = clordid.encode(data, cursor);
        cursor = execId.encode(data, cursor);
        cursor = mpidOptional.encode(data, cursor);
        cursor = ordStatus.encode(data, cursor);
        cursor = symbol.encode(data, cursor);
        cursor = symbolSfx.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = ordType.encode(data, cursor);
        cursor = orderQty.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = timeInForce.encode(data, cursor);
        cursor = orderCapacity.encode(data, cursor);
        cursor = custOrderCapacity.encode(data, cursor);
        cursor = execInst.encode(data, cursor);
        cursor = pegOffsetValue.encode(data, cursor);
        cursor = pegPriceType.encode(data, cursor);
        cursor = expireTime.encode(data, cursor);
        cursor = minQty.encode(data, cursor);
        cursor = displayQty.encode(data, cursor);
        cursor = displayMethod.encode(data, cursor);
        cursor = reserveReplenishTiming.encode(data, cursor);
        cursor = displayMinIncr.encode(data, cursor);
        cursor = locateReqd.encode(data, cursor);
        cursor = repriceFrequency.encode(data, cursor);
        cursor = repriceBehavior.encode(data, cursor);
        cursor = cancelGroupId.encode(data, cursor);
        cursor = stpGroupId.encode(data, cursor);
        cursor = selfTradePrevention.encode(data, cursor);
        cursor = riskGroupId.encode(data, cursor);
        cursor = leavesQty.encode(data, cursor);
        cursor = cumQty.encode(data, cursor);
        cursor = transactTime.encode(data, cursor);
        cursor = linkIdOptional.encode(data, cursor);
        cursor = locateBrokerOptional.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[BYTE_LENGTH];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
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
        for (Field field : fields) {
            if (!field.isDecoded()) {
                return Optional.of(field);
            }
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
            case "SendingTime" -> Optional.of(sendingTime);
            case "OrderId" -> Optional.of(orderId);
            case "Clordid" -> Optional.of(clordid);
            case "ExecId" -> Optional.of(execId);
            case "MpidOptional" -> Optional.of(mpidOptional);
            case "OrdStatus" -> Optional.of(ordStatus);
            case "Symbol" -> Optional.of(symbol);
            case "SymbolSfx" -> Optional.of(symbolSfx);
            case "Side" -> Optional.of(side);
            case "OrdType" -> Optional.of(ordType);
            case "OrderQty" -> Optional.of(orderQty);
            case "Price" -> Optional.of(price);
            case "TimeInForce" -> Optional.of(timeInForce);
            case "OrderCapacity" -> Optional.of(orderCapacity);
            case "CustOrderCapacity" -> Optional.of(custOrderCapacity);
            case "ExecInst" -> Optional.of(execInst);
            case "PegOffsetValue" -> Optional.of(pegOffsetValue);
            case "PegPriceType" -> Optional.of(pegPriceType);
            case "ExpireTime" -> Optional.of(expireTime);
            case "MinQty" -> Optional.of(minQty);
            case "DisplayQty" -> Optional.of(displayQty);
            case "DisplayMethod" -> Optional.of(displayMethod);
            case "ReserveReplenishTiming" -> Optional.of(reserveReplenishTiming);
            case "DisplayMinIncr" -> Optional.of(displayMinIncr);
            case "LocateReqd" -> Optional.of(locateReqd);
            case "RepriceFrequency" -> Optional.of(repriceFrequency);
            case "RepriceBehavior" -> Optional.of(repriceBehavior);
            case "CancelGroupId" -> Optional.of(cancelGroupId);
            case "StpGroupId" -> Optional.of(stpGroupId);
            case "SelfTradePrevention" -> Optional.of(selfTradePrevention);
            case "RiskGroupId" -> Optional.of(riskGroupId);
            case "LeavesQty" -> Optional.of(leavesQty);
            case "CumQty" -> Optional.of(cumQty);
            case "TransactTime" -> Optional.of(transactTime);
            case "LinkIdOptional" -> Optional.of(linkIdOptional);
            case "LocateBrokerOptional" -> Optional.of(locateBrokerOptional);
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
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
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
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}

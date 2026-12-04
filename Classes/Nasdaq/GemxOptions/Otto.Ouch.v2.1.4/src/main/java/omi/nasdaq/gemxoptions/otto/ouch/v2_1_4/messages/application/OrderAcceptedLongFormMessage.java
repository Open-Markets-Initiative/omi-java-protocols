package omi.nasdaq.gemxoptions.otto.ouch.v2_1_4.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nasdaq.gemxoptions.otto.ouch.v2_1_4.fields.AloInstField;
import omi.nasdaq.gemxoptions.otto.ouch.v2_1_4.fields.AuctionIdField;
import omi.nasdaq.gemxoptions.otto.ouch.v2_1_4.fields.AuctionTypeField;
import omi.nasdaq.gemxoptions.otto.ouch.v2_1_4.fields.CapacityField;
import omi.nasdaq.gemxoptions.otto.ouch.v2_1_4.fields.ClOrdIdField;
import omi.nasdaq.gemxoptions.otto.ouch.v2_1_4.fields.ClearingAccountField;
import omi.nasdaq.gemxoptions.otto.ouch.v2_1_4.fields.CmtaField;
import omi.nasdaq.gemxoptions.otto.ouch.v2_1_4.fields.CustAcctField;
import omi.nasdaq.gemxoptions.otto.ouch.v2_1_4.fields.DisclosureMaskField;
import omi.nasdaq.gemxoptions.otto.ouch.v2_1_4.fields.DisplayHighQtyField;
import omi.nasdaq.gemxoptions.otto.ouch.v2_1_4.fields.DisplayLowQtyField;
import omi.nasdaq.gemxoptions.otto.ouch.v2_1_4.fields.DisplayMethodField;
import omi.nasdaq.gemxoptions.otto.ouch.v2_1_4.fields.DisplayQtyField;
import omi.nasdaq.gemxoptions.otto.ouch.v2_1_4.fields.DisplayWhenField;
import omi.nasdaq.gemxoptions.otto.ouch.v2_1_4.fields.FirmIdField;
import omi.nasdaq.gemxoptions.otto.ouch.v2_1_4.fields.FlashInstField;
import omi.nasdaq.gemxoptions.otto.ouch.v2_1_4.fields.InstrumentIdField;
import omi.nasdaq.gemxoptions.otto.ouch.v2_1_4.fields.IsoField;
import omi.nasdaq.gemxoptions.otto.ouch.v2_1_4.fields.MinQtyField;
import omi.nasdaq.gemxoptions.otto.ouch.v2_1_4.fields.OccAccountField;
import omi.nasdaq.gemxoptions.otto.ouch.v2_1_4.fields.OrderIdField;
import omi.nasdaq.gemxoptions.otto.ouch.v2_1_4.fields.OrderTypeField;
import omi.nasdaq.gemxoptions.otto.ouch.v2_1_4.fields.PersistInstField;
import omi.nasdaq.gemxoptions.otto.ouch.v2_1_4.fields.PositionEffectMaskField;
import omi.nasdaq.gemxoptions.otto.ouch.v2_1_4.fields.PreferredPartyField;
import omi.nasdaq.gemxoptions.otto.ouch.v2_1_4.fields.PriceField;
import omi.nasdaq.gemxoptions.otto.ouch.v2_1_4.fields.QuantityField;
import omi.nasdaq.gemxoptions.otto.ouch.v2_1_4.fields.SideField;
import omi.nasdaq.gemxoptions.otto.ouch.v2_1_4.fields.StockLegMpidField;
import omi.nasdaq.gemxoptions.otto.ouch.v2_1_4.fields.StockLegShortSaleField;
import omi.nasdaq.gemxoptions.otto.ouch.v2_1_4.fields.TifField;
import omi.nasdaq.gemxoptions.otto.ouch.v2_1_4.fields.TimestampField;
import omi.nasdaq.gemxoptions.otto.ouch.v2_1_4.types.Field;
import omi.nasdaq.gemxoptions.otto.ouch.v2_1_4.types.Message;
import omi.nasdaq.gemxoptions.otto.ouch.v2_1_4.types.PrintOptions;

/**
 * Represents the OrderAcceptedLongFormMessage message from the Otto protocol.
 *
 * <p>This message is used to acknowledge a valid order submitted via New Order (Long Form).</p>
 */
public final class OrderAcceptedLongFormMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'a';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 110;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Order Accepted Long Form Message";

    /**
     * Nanoseconds since midnight
     */
    private final TimestampField timestampField = new TimestampField();

    /**
     * Firm ID (e.g. ABCD, 123A)
     */
    private final FirmIdField firmId = new FirmIdField();

    /**
     * Instrument ID, as specified by Option Directory notifications
     */
    private final InstrumentIdField instrumentId = new InstrumentIdField();

    /**
     * Day-unique Order identifier assigned by exchange
     */
    private final OrderIdField orderId = new OrderIdField();

    /**
     * See Client Order Id
     */
    private final ClOrdIdField clOrdId = new ClOrdIdField();

    /**
     * CMTA
     */
    private final CmtaField cmta = new CmtaField();

    /**
     * Sub-account/MM Identifier at the registered exchange
     */
    private final ClearingAccountField clearingAccount = new ClearingAccountField();

    /**
     * OCC # to use for clearing (give up)
     */
    private final OccAccountField occAccount = new OccAccountField();

    /**
     * Account on the customer system (pass-through)
     */
    private final CustAcctField custAcct = new CustAcctField();

    /**
     * IFI of the preferred Market Maker. Blank if none.
     */
    private final PreferredPartyField preferredParty = new PreferredPartyField();

    /**
     * N=Not ALO, R=Re-price, C=Cancel
     */
    private final AloInstField aloInst = new AloInstField();

    /**
     * N=Not ISO, I=ISO
     */
    private final IsoField iso = new IsoField();

    /**
     * B=Buy, S=Sell
     */
    private final SideField side = new SideField();

    /**
     * L=Limit, M=Market
     */
    private final OrderTypeField orderType = new OrderTypeField();

    /**
     * Limit price. Should be set to 0 if Order Type = M.
     */
    private final PriceField price = new PriceField();

    /**
     * Number of contracts
     */
    private final QuantityField quantity = new QuantityField();

    /**
     * 0 or Quantity
     */
    private final MinQtyField minQty = new MinQtyField();

    /**
     * See Time in Force Field (TIF)
     */
    private final TifField tif = new TifField();

    /**
     * See Order Capacity Field
     */
    private final CapacityField capacity = new CapacityField();

    /**
     * See Auction Type Field
     */
    private final AuctionTypeField auctionType = new AuctionTypeField();

    /**
     * Identifies the Auction being responded. 0 if this order is not an auction response.
     */
    private final AuctionIdField auctionId = new AuctionIdField();

    /**
     * Auction (DNF) - Only non-customer orders can opt out of Flash Auction This instruction is ignored for complex orders
     */
    private final FlashInstField flashInst = new FlashInstField();

    /**
     * See Disclosure Mask Field
     */
    private final DisclosureMaskField disclosureMask = new DisclosureMaskField();

    /**
     * Initial Display Quantity
     */
    private final DisplayQtyField displayQty = new DisplayQtyField();

    /**
     * I=Immediate, E=Exhaust, N=N/A
     */
    private final DisplayWhenField displayWhen = new DisplayWhenField();

    /**
     * I=Initial, R=Random, N=None
     */
    private final DisplayMethodField displayMethod = new DisplayMethodField();

    /**
     * If DisplayMethod = Random
     */
    private final DisplayLowQtyField displayLowQty = new DisplayLowQtyField();

    /**
     * If DisplayMethod = Random
     */
    private final DisplayHighQtyField displayHighQty = new DisplayHighQtyField();

    /**
     * See Position Effect Mask Field
     */
    private final PositionEffectMaskField positionEffectMask = new PositionEffectMaskField();

    /**
     * If this is a multi-leg order for a stock combo where stock leg is on the Sell side StockLegShortSale may be set to H or E. In all other cases value N should be used.
     */
    private final StockLegShortSaleField stockLegShortSale = new StockLegShortSaleField();

    /**
     * Give-up for the stock leg
     */
    private final StockLegMpidField stockLegMpid = new StockLegMpidField();

    /**
     * N=Do not persist, P=Persist (Reinstate on System Failure)
     */
    private final PersistInstField persistInst = new PersistInstField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(timestampField, firmId, instrumentId, orderId, clOrdId, cmta, clearingAccount, occAccount, custAcct, preferredParty, aloInst, iso, side, orderType, price, quantity, minQty, tif, capacity, auctionType, auctionId, flashInst, disclosureMask, displayQty, displayWhen, displayMethod, displayLowQty, displayHighQty, positionEffectMask, stockLegShortSale, stockLegMpid, persistInst);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Nanoseconds since midnight
     *
     * @return the Timestamp field
     */
    public TimestampField timestampField() {
        return timestampField;
    }

    /**
     * Firm ID (e.g. ABCD, 123A)
     *
     * @return the FirmId field
     */
    public FirmIdField firmId() {
        return firmId;
    }

    /**
     * Instrument ID, as specified by Option Directory notifications
     *
     * @return the InstrumentId field
     */
    public InstrumentIdField instrumentId() {
        return instrumentId;
    }

    /**
     * Day-unique Order identifier assigned by exchange
     *
     * @return the OrderId field
     */
    public OrderIdField orderId() {
        return orderId;
    }

    /**
     * See Client Order Id
     *
     * @return the ClOrdId field
     */
    public ClOrdIdField clOrdId() {
        return clOrdId;
    }

    /**
     * CMTA
     *
     * @return the Cmta field
     */
    public CmtaField cmta() {
        return cmta;
    }

    /**
     * Sub-account/MM Identifier at the registered exchange
     *
     * @return the ClearingAccount field
     */
    public ClearingAccountField clearingAccount() {
        return clearingAccount;
    }

    /**
     * OCC # to use for clearing (give up)
     *
     * @return the OccAccount field
     */
    public OccAccountField occAccount() {
        return occAccount;
    }

    /**
     * Account on the customer system (pass-through)
     *
     * @return the CustAcct field
     */
    public CustAcctField custAcct() {
        return custAcct;
    }

    /**
     * IFI of the preferred Market Maker. Blank if none.
     *
     * @return the PreferredParty field
     */
    public PreferredPartyField preferredParty() {
        return preferredParty;
    }

    /**
     * N=Not ALO, R=Re-price, C=Cancel
     *
     * @return the AloInst field
     */
    public AloInstField aloInst() {
        return aloInst;
    }

    /**
     * N=Not ISO, I=ISO
     *
     * @return the Iso field
     */
    public IsoField iso() {
        return iso;
    }

    /**
     * B=Buy, S=Sell
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
    }

    /**
     * L=Limit, M=Market
     *
     * @return the OrderType field
     */
    public OrderTypeField orderType() {
        return orderType;
    }

    /**
     * Limit price. Should be set to 0 if Order Type = M.
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Number of contracts
     *
     * @return the Quantity field
     */
    public QuantityField quantity() {
        return quantity;
    }

    /**
     * 0 or Quantity
     *
     * @return the MinQty field
     */
    public MinQtyField minQty() {
        return minQty;
    }

    /**
     * See Time in Force Field (TIF)
     *
     * @return the Tif field
     */
    public TifField tif() {
        return tif;
    }

    /**
     * See Order Capacity Field
     *
     * @return the Capacity field
     */
    public CapacityField capacity() {
        return capacity;
    }

    /**
     * See Auction Type Field
     *
     * @return the AuctionType field
     */
    public AuctionTypeField auctionType() {
        return auctionType;
    }

    /**
     * Identifies the Auction being responded. 0 if this order is not an auction response.
     *
     * @return the AuctionId field
     */
    public AuctionIdField auctionId() {
        return auctionId;
    }

    /**
     * Auction (DNF) - Only non-customer orders can opt out of Flash Auction This instruction is ignored for complex orders
     *
     * @return the FlashInst field
     */
    public FlashInstField flashInst() {
        return flashInst;
    }

    /**
     * See Disclosure Mask Field
     *
     * @return the DisclosureMask field
     */
    public DisclosureMaskField disclosureMask() {
        return disclosureMask;
    }

    /**
     * Initial Display Quantity
     *
     * @return the DisplayQty field
     */
    public DisplayQtyField displayQty() {
        return displayQty;
    }

    /**
     * I=Immediate, E=Exhaust, N=N/A
     *
     * @return the DisplayWhen field
     */
    public DisplayWhenField displayWhen() {
        return displayWhen;
    }

    /**
     * I=Initial, R=Random, N=None
     *
     * @return the DisplayMethod field
     */
    public DisplayMethodField displayMethod() {
        return displayMethod;
    }

    /**
     * If DisplayMethod = Random
     *
     * @return the DisplayLowQty field
     */
    public DisplayLowQtyField displayLowQty() {
        return displayLowQty;
    }

    /**
     * If DisplayMethod = Random
     *
     * @return the DisplayHighQty field
     */
    public DisplayHighQtyField displayHighQty() {
        return displayHighQty;
    }

    /**
     * See Position Effect Mask Field
     *
     * @return the PositionEffectMask field
     */
    public PositionEffectMaskField positionEffectMask() {
        return positionEffectMask;
    }

    /**
     * If this is a multi-leg order for a stock combo where stock leg is on the Sell side StockLegShortSale may be set to H or E. In all other cases value N should be used.
     *
     * @return the StockLegShortSale field
     */
    public StockLegShortSaleField stockLegShortSale() {
        return stockLegShortSale;
    }

    /**
     * Give-up for the stock leg
     *
     * @return the StockLegMpid field
     */
    public StockLegMpidField stockLegMpid() {
        return stockLegMpid;
    }

    /**
     * N=Do not persist, P=Persist (Reinstate on System Failure)
     *
     * @return the PersistInst field
     */
    public PersistInstField persistInst() {
        return persistInst;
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
        return Optional.empty();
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
        if (!timestampField.parse(data, cursor)) {
            return false;
        }
        cursor += TimestampField.BYTE_LENGTH;
        if (!firmId.parse(data, cursor)) {
            return false;
        }
        cursor += FirmIdField.BYTE_LENGTH;
        if (!instrumentId.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentIdField.BYTE_LENGTH;
        if (!orderId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderIdField.BYTE_LENGTH;
        if (!clOrdId.parse(data, cursor)) {
            return false;
        }
        cursor += ClOrdIdField.BYTE_LENGTH;
        if (!cmta.parse(data, cursor)) {
            return false;
        }
        cursor += CmtaField.BYTE_LENGTH;
        if (!clearingAccount.parse(data, cursor)) {
            return false;
        }
        cursor += ClearingAccountField.BYTE_LENGTH;
        if (!occAccount.parse(data, cursor)) {
            return false;
        }
        cursor += OccAccountField.BYTE_LENGTH;
        if (!custAcct.parse(data, cursor)) {
            return false;
        }
        cursor += CustAcctField.BYTE_LENGTH;
        if (!preferredParty.parse(data, cursor)) {
            return false;
        }
        cursor += PreferredPartyField.BYTE_LENGTH;
        if (!aloInst.parse(data, cursor)) {
            return false;
        }
        cursor += AloInstField.BYTE_LENGTH;
        if (!iso.parse(data, cursor)) {
            return false;
        }
        cursor += IsoField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!orderType.parse(data, cursor)) {
            return false;
        }
        cursor += OrderTypeField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!quantity.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityField.BYTE_LENGTH;
        if (!minQty.parse(data, cursor)) {
            return false;
        }
        cursor += MinQtyField.BYTE_LENGTH;
        if (!tif.parse(data, cursor)) {
            return false;
        }
        cursor += TifField.BYTE_LENGTH;
        if (!capacity.parse(data, cursor)) {
            return false;
        }
        cursor += CapacityField.BYTE_LENGTH;
        if (!auctionType.parse(data, cursor)) {
            return false;
        }
        cursor += AuctionTypeField.BYTE_LENGTH;
        if (!auctionId.parse(data, cursor)) {
            return false;
        }
        cursor += AuctionIdField.BYTE_LENGTH;
        if (!flashInst.parse(data, cursor)) {
            return false;
        }
        cursor += FlashInstField.BYTE_LENGTH;
        if (!disclosureMask.parse(data, cursor)) {
            return false;
        }
        cursor += DisclosureMaskField.BYTE_LENGTH;
        if (!displayQty.parse(data, cursor)) {
            return false;
        }
        cursor += DisplayQtyField.BYTE_LENGTH;
        if (!displayWhen.parse(data, cursor)) {
            return false;
        }
        cursor += DisplayWhenField.BYTE_LENGTH;
        if (!displayMethod.parse(data, cursor)) {
            return false;
        }
        cursor += DisplayMethodField.BYTE_LENGTH;
        if (!displayLowQty.parse(data, cursor)) {
            return false;
        }
        cursor += DisplayLowQtyField.BYTE_LENGTH;
        if (!displayHighQty.parse(data, cursor)) {
            return false;
        }
        cursor += DisplayHighQtyField.BYTE_LENGTH;
        if (!positionEffectMask.parse(data, cursor)) {
            return false;
        }
        cursor += PositionEffectMaskField.BYTE_LENGTH;
        if (!stockLegShortSale.parse(data, cursor)) {
            return false;
        }
        cursor += StockLegShortSaleField.BYTE_LENGTH;
        if (!stockLegMpid.parse(data, cursor)) {
            return false;
        }
        cursor += StockLegMpidField.BYTE_LENGTH;
        return persistInst.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = timestampField.encode(data, cursor);
        cursor = firmId.encode(data, cursor);
        cursor = instrumentId.encode(data, cursor);
        cursor = orderId.encode(data, cursor);
        cursor = clOrdId.encode(data, cursor);
        cursor = cmta.encode(data, cursor);
        cursor = clearingAccount.encode(data, cursor);
        cursor = occAccount.encode(data, cursor);
        cursor = custAcct.encode(data, cursor);
        cursor = preferredParty.encode(data, cursor);
        cursor = aloInst.encode(data, cursor);
        cursor = iso.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = orderType.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = quantity.encode(data, cursor);
        cursor = minQty.encode(data, cursor);
        cursor = tif.encode(data, cursor);
        cursor = capacity.encode(data, cursor);
        cursor = auctionType.encode(data, cursor);
        cursor = auctionId.encode(data, cursor);
        cursor = flashInst.encode(data, cursor);
        cursor = disclosureMask.encode(data, cursor);
        cursor = displayQty.encode(data, cursor);
        cursor = displayWhen.encode(data, cursor);
        cursor = displayMethod.encode(data, cursor);
        cursor = displayLowQty.encode(data, cursor);
        cursor = displayHighQty.encode(data, cursor);
        cursor = positionEffectMask.encode(data, cursor);
        cursor = stockLegShortSale.encode(data, cursor);
        cursor = stockLegMpid.encode(data, cursor);
        cursor = persistInst.encode(data, cursor);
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
            case "Timestamp" -> Optional.of(timestampField);
            case "FirmId" -> Optional.of(firmId);
            case "InstrumentId" -> Optional.of(instrumentId);
            case "OrderId" -> Optional.of(orderId);
            case "ClOrdId" -> Optional.of(clOrdId);
            case "Cmta" -> Optional.of(cmta);
            case "ClearingAccount" -> Optional.of(clearingAccount);
            case "OccAccount" -> Optional.of(occAccount);
            case "CustAcct" -> Optional.of(custAcct);
            case "PreferredParty" -> Optional.of(preferredParty);
            case "AloInst" -> Optional.of(aloInst);
            case "Iso" -> Optional.of(iso);
            case "Side" -> Optional.of(side);
            case "OrderType" -> Optional.of(orderType);
            case "Price" -> Optional.of(price);
            case "Quantity" -> Optional.of(quantity);
            case "MinQty" -> Optional.of(minQty);
            case "Tif" -> Optional.of(tif);
            case "Capacity" -> Optional.of(capacity);
            case "AuctionType" -> Optional.of(auctionType);
            case "AuctionId" -> Optional.of(auctionId);
            case "FlashInst" -> Optional.of(flashInst);
            case "DisclosureMask" -> Optional.of(disclosureMask);
            case "DisplayQty" -> Optional.of(displayQty);
            case "DisplayWhen" -> Optional.of(displayWhen);
            case "DisplayMethod" -> Optional.of(displayMethod);
            case "DisplayLowQty" -> Optional.of(displayLowQty);
            case "DisplayHighQty" -> Optional.of(displayHighQty);
            case "PositionEffectMask" -> Optional.of(positionEffectMask);
            case "StockLegShortSale" -> Optional.of(stockLegShortSale);
            case "StockLegMpid" -> Optional.of(stockLegMpid);
            case "PersistInst" -> Optional.of(persistInst);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OrderAcceptedLongFormMessage message)) {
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
        if (!(other instanceof OrderAcceptedLongFormMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}

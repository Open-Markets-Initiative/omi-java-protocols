package omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.BuyClientIdField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.BuyExecutingTraderField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.BuyInvestmentDecisionMakerField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.BuyMiFidFlagsField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.BuyPartyRoleQualifiersField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.BuySideClOrdIdField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.BuySideClearingAccountField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.BuySideFirmIdField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.BuySideOrderCapacityField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.BuySideOrderQuantityField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.BuySidePartyRoleField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.CrossIdField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.CrossTypeField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.MtfCommonSymbolField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.OrderTypeField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.PriceField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.SellClientIdField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.SellExecutingTraderField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.SellInvestmentDecisionMakerField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.SellMiFidFlagsField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.SellPartyRoleQualifiersField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.SellSideClOrdIdField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.SellSideClearingAccountField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.SellSideFirmIdField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.SellSideOrderCapacityField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.SellSideOrderQuantityField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.SellSidePartyRoleField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.TifField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.types.Field;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.types.Message;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.types.PrintOptions;

/**
 * Represents the NewCrossBtfMessage message from the NativeTradingGateway protocol.
 *
 * <p>Allows the client to submit a BTF pre-arranged Trade.</p>
 */
public final class NewCrossBtfMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'C';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 151;

    /**
     * This message's declared name.
     */
    public static final String NAME = "New Cross Btf Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 47, 4, 103, 4 };

    /**
     * An identifier of the BTF pre-arranged Trade.
     */
    private final CrossIdField crossId = new CrossIdField();

    /**
     * The type of the BTF pre-arranged Trade.
     */
    private final CrossTypeField crossType = new CrossTypeField();

    /**
     * Client specified identifier of the buy side.
     */
    private final BuySideClOrdIdField buySideClOrdId = new BuySideClOrdIdField();

    /**
     * Capacity of the buy side.
     */
    private final BuySideOrderCapacityField buySideOrderCapacity = new BuySideOrderCapacityField();

    /**
     * Clearing Account Type.
     */
    private final BuySideClearingAccountField buySideClearingAccount = new BuySideClearingAccountField();

    /**
     * Total quantity of the BTF pre-arranged Trade.
     */
    private final BuySideOrderQuantityField buySideOrderQuantity = new BuySideOrderQuantityField();

    /**
     * Identifier of the Buy Side Firm.
     */
    private final BuySideFirmIdField buySideFirmId = new BuySideFirmIdField();

    /**
     * Role of the specified Firm.
     */
    private final BuySidePartyRoleField buySidePartyRole = new BuySidePartyRoleField();

    /**
     * Buy side flags identifying DEA involvement, Algo and liquidity provision activity
     */
    private final BuyMiFidFlagsField buyMiFidFlags = new BuyMiFidFlagsField();

    /**
     * Identifier of the client. Short codes 4 - 4294967295.
     */
    private final BuyClientIdField buyClientId = new BuyClientIdField();

    /**
     * Identifier of the trading member/participant who made investment decision.
     */
    private final BuyInvestmentDecisionMakerField buyInvestmentDecisionMaker = new BuyInvestmentDecisionMakerField();

    /**
     * Identifier of the trading member/participant who made the execution decision.
     */
    private final BuyExecutingTraderField buyExecutingTrader = new BuyExecutingTraderField();

    /**
     * Further qualification for the buy side Client ID, Investment Decision Maker and Executing Trader identifiers
     */
    private final BuyPartyRoleQualifiersField buyPartyRoleQualifiers = new BuyPartyRoleQualifiersField();

    /**
     * Client specified identifier of the sell side.
     */
    private final SellSideClOrdIdField sellSideClOrdId = new SellSideClOrdIdField();

    /**
     * Capacity of the sell side.
     */
    private final SellSideOrderCapacityField sellSideOrderCapacity = new SellSideOrderCapacityField();

    /**
     * Clearing Account Type.
     */
    private final SellSideClearingAccountField sellSideClearingAccount = new SellSideClearingAccountField();

    /**
     * Total quantity of the BTF pre-arranged Trade.
     */
    private final SellSideOrderQuantityField sellSideOrderQuantity = new SellSideOrderQuantityField();

    /**
     * Identifier of the Sell Side Firm.
     */
    private final SellSideFirmIdField sellSideFirmId = new SellSideFirmIdField();

    /**
     * Role of the specified Firm.
     */
    private final SellSidePartyRoleField sellSidePartyRole = new SellSidePartyRoleField();

    /**
     * Sell side flags identifying DEA involvement, Algo and liquidity provision activity
     */
    private final SellMiFidFlagsField sellMiFidFlags = new SellMiFidFlagsField();

    /**
     * Identifier of the client. Short codes 4 - 4294967295.
     */
    private final SellClientIdField sellClientId = new SellClientIdField();

    /**
     * Identifier of the trading member/participant who made investment decision.
     */
    private final SellInvestmentDecisionMakerField sellInvestmentDecisionMaker = new SellInvestmentDecisionMakerField();

    /**
     * Identifier of the trading member/participant who made the execution decision.
     */
    private final SellExecutingTraderField sellExecutingTrader = new SellExecutingTraderField();

    /**
     * Further qualification for the sell side Client ID, Investment Decision Maker and Executing Trader identifiers
     */
    private final SellPartyRoleQualifiersField sellPartyRoleQualifiers = new SellPartyRoleQualifiersField();

    /**
     * MTF Common Symbol of the instrument.
     */
    private final MtfCommonSymbolField mtfCommonSymbol = new MtfCommonSymbolField();

    /**
     * Price of the BTF.
     */
    private final PriceField price = new PriceField();

    /**
     * Type of order.
     */
    private final OrderTypeField orderType = new OrderTypeField();

    /**
     * Time qualifier of the order.
     */
    private final TifField tif = new TifField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(crossId, crossType, buySideClOrdId, buySideOrderCapacity, buySideClearingAccount, buySideOrderQuantity, buySideFirmId, buySidePartyRole, buyMiFidFlags, buyClientId, buyInvestmentDecisionMaker, buyExecutingTrader, buyPartyRoleQualifiers, sellSideClOrdId, sellSideOrderCapacity, sellSideClearingAccount, sellSideOrderQuantity, sellSideFirmId, sellSidePartyRole, sellMiFidFlags, sellClientId, sellInvestmentDecisionMaker, sellExecutingTrader, sellPartyRoleQualifiers, mtfCommonSymbol, price, orderType, tif);

    private byte[] buffer;

    private boolean decoded;

    /**
     * An identifier of the BTF pre-arranged Trade.
     *
     * @return the CrossId field
     */
    public CrossIdField crossId() {
        return crossId;
    }

    /**
     * The type of the BTF pre-arranged Trade.
     *
     * @return the CrossType field
     */
    public CrossTypeField crossType() {
        return crossType;
    }

    /**
     * Client specified identifier of the buy side.
     *
     * @return the BuySideClOrdId field
     */
    public BuySideClOrdIdField buySideClOrdId() {
        return buySideClOrdId;
    }

    /**
     * Capacity of the buy side.
     *
     * @return the BuySideOrderCapacity field
     */
    public BuySideOrderCapacityField buySideOrderCapacity() {
        return buySideOrderCapacity;
    }

    /**
     * Clearing Account Type.
     *
     * @return the BuySideClearingAccount field
     */
    public BuySideClearingAccountField buySideClearingAccount() {
        return buySideClearingAccount;
    }

    /**
     * Total quantity of the BTF pre-arranged Trade.
     *
     * @return the BuySideOrderQuantity field
     */
    public BuySideOrderQuantityField buySideOrderQuantity() {
        return buySideOrderQuantity;
    }

    /**
     * Identifier of the Buy Side Firm.
     *
     * @return the BuySideFirmId field
     */
    public BuySideFirmIdField buySideFirmId() {
        return buySideFirmId;
    }

    /**
     * Role of the specified Firm.
     *
     * @return the BuySidePartyRole field
     */
    public BuySidePartyRoleField buySidePartyRole() {
        return buySidePartyRole;
    }

    /**
     * Buy side flags identifying DEA involvement, Algo and liquidity provision activity
     *
     * @return the BuyMiFidFlags field
     */
    public BuyMiFidFlagsField buyMiFidFlags() {
        return buyMiFidFlags;
    }

    /**
     * Identifier of the client. Short codes 4 - 4294967295.
     *
     * @return the BuyClientId field
     */
    public BuyClientIdField buyClientId() {
        return buyClientId;
    }

    /**
     * Identifier of the trading member/participant who made investment decision.
     *
     * @return the BuyInvestmentDecisionMaker field
     */
    public BuyInvestmentDecisionMakerField buyInvestmentDecisionMaker() {
        return buyInvestmentDecisionMaker;
    }

    /**
     * Identifier of the trading member/participant who made the execution decision.
     *
     * @return the BuyExecutingTrader field
     */
    public BuyExecutingTraderField buyExecutingTrader() {
        return buyExecutingTrader;
    }

    /**
     * Further qualification for the buy side Client ID, Investment Decision Maker and Executing Trader identifiers
     *
     * @return the BuyPartyRoleQualifiers field
     */
    public BuyPartyRoleQualifiersField buyPartyRoleQualifiers() {
        return buyPartyRoleQualifiers;
    }

    /**
     * Client specified identifier of the sell side.
     *
     * @return the SellSideClOrdId field
     */
    public SellSideClOrdIdField sellSideClOrdId() {
        return sellSideClOrdId;
    }

    /**
     * Capacity of the sell side.
     *
     * @return the SellSideOrderCapacity field
     */
    public SellSideOrderCapacityField sellSideOrderCapacity() {
        return sellSideOrderCapacity;
    }

    /**
     * Clearing Account Type.
     *
     * @return the SellSideClearingAccount field
     */
    public SellSideClearingAccountField sellSideClearingAccount() {
        return sellSideClearingAccount;
    }

    /**
     * Total quantity of the BTF pre-arranged Trade.
     *
     * @return the SellSideOrderQuantity field
     */
    public SellSideOrderQuantityField sellSideOrderQuantity() {
        return sellSideOrderQuantity;
    }

    /**
     * Identifier of the Sell Side Firm.
     *
     * @return the SellSideFirmId field
     */
    public SellSideFirmIdField sellSideFirmId() {
        return sellSideFirmId;
    }

    /**
     * Role of the specified Firm.
     *
     * @return the SellSidePartyRole field
     */
    public SellSidePartyRoleField sellSidePartyRole() {
        return sellSidePartyRole;
    }

    /**
     * Sell side flags identifying DEA involvement, Algo and liquidity provision activity
     *
     * @return the SellMiFidFlags field
     */
    public SellMiFidFlagsField sellMiFidFlags() {
        return sellMiFidFlags;
    }

    /**
     * Identifier of the client. Short codes 4 - 4294967295.
     *
     * @return the SellClientId field
     */
    public SellClientIdField sellClientId() {
        return sellClientId;
    }

    /**
     * Identifier of the trading member/participant who made investment decision.
     *
     * @return the SellInvestmentDecisionMaker field
     */
    public SellInvestmentDecisionMakerField sellInvestmentDecisionMaker() {
        return sellInvestmentDecisionMaker;
    }

    /**
     * Identifier of the trading member/participant who made the execution decision.
     *
     * @return the SellExecutingTrader field
     */
    public SellExecutingTraderField sellExecutingTrader() {
        return sellExecutingTrader;
    }

    /**
     * Further qualification for the sell side Client ID, Investment Decision Maker and Executing Trader identifiers
     *
     * @return the SellPartyRoleQualifiers field
     */
    public SellPartyRoleQualifiersField sellPartyRoleQualifiers() {
        return sellPartyRoleQualifiers;
    }

    /**
     * MTF Common Symbol of the instrument.
     *
     * @return the MtfCommonSymbol field
     */
    public MtfCommonSymbolField mtfCommonSymbol() {
        return mtfCommonSymbol;
    }

    /**
     * Price of the BTF.
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Type of order.
     *
     * @return the OrderType field
     */
    public OrderTypeField orderType() {
        return orderType;
    }

    /**
     * Time qualifier of the order.
     *
     * @return the Tif field
     */
    public TifField tif() {
        return tif;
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
        return PADDING.clone();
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
        if (!crossId.parse(data, cursor)) {
            return false;
        }
        cursor += CrossIdField.BYTE_LENGTH;
        if (!crossType.parse(data, cursor)) {
            return false;
        }
        cursor += CrossTypeField.BYTE_LENGTH;
        if (!buySideClOrdId.parse(data, cursor)) {
            return false;
        }
        cursor += BuySideClOrdIdField.BYTE_LENGTH;
        if (!buySideOrderCapacity.parse(data, cursor)) {
            return false;
        }
        cursor += BuySideOrderCapacityField.BYTE_LENGTH;
        if (!buySideClearingAccount.parse(data, cursor)) {
            return false;
        }
        cursor += BuySideClearingAccountField.BYTE_LENGTH;
        if (!buySideOrderQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += BuySideOrderQuantityField.BYTE_LENGTH;
        cursor += 4; // padding
        if (!buySideFirmId.parse(data, cursor)) {
            return false;
        }
        cursor += BuySideFirmIdField.BYTE_LENGTH;
        if (!buySidePartyRole.parse(data, cursor)) {
            return false;
        }
        cursor += BuySidePartyRoleField.BYTE_LENGTH;
        if (!buyMiFidFlags.parse(data, cursor)) {
            return false;
        }
        cursor += BuyMiFidFlagsField.BYTE_LENGTH;
        if (!buyClientId.parse(data, cursor)) {
            return false;
        }
        cursor += BuyClientIdField.BYTE_LENGTH;
        if (!buyInvestmentDecisionMaker.parse(data, cursor)) {
            return false;
        }
        cursor += BuyInvestmentDecisionMakerField.BYTE_LENGTH;
        if (!buyExecutingTrader.parse(data, cursor)) {
            return false;
        }
        cursor += BuyExecutingTraderField.BYTE_LENGTH;
        if (!buyPartyRoleQualifiers.parse(data, cursor)) {
            return false;
        }
        cursor += BuyPartyRoleQualifiersField.BYTE_LENGTH;
        if (!sellSideClOrdId.parse(data, cursor)) {
            return false;
        }
        cursor += SellSideClOrdIdField.BYTE_LENGTH;
        if (!sellSideOrderCapacity.parse(data, cursor)) {
            return false;
        }
        cursor += SellSideOrderCapacityField.BYTE_LENGTH;
        if (!sellSideClearingAccount.parse(data, cursor)) {
            return false;
        }
        cursor += SellSideClearingAccountField.BYTE_LENGTH;
        if (!sellSideOrderQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += SellSideOrderQuantityField.BYTE_LENGTH;
        cursor += 4; // padding
        if (!sellSideFirmId.parse(data, cursor)) {
            return false;
        }
        cursor += SellSideFirmIdField.BYTE_LENGTH;
        if (!sellSidePartyRole.parse(data, cursor)) {
            return false;
        }
        cursor += SellSidePartyRoleField.BYTE_LENGTH;
        if (!sellMiFidFlags.parse(data, cursor)) {
            return false;
        }
        cursor += SellMiFidFlagsField.BYTE_LENGTH;
        if (!sellClientId.parse(data, cursor)) {
            return false;
        }
        cursor += SellClientIdField.BYTE_LENGTH;
        if (!sellInvestmentDecisionMaker.parse(data, cursor)) {
            return false;
        }
        cursor += SellInvestmentDecisionMakerField.BYTE_LENGTH;
        if (!sellExecutingTrader.parse(data, cursor)) {
            return false;
        }
        cursor += SellExecutingTraderField.BYTE_LENGTH;
        if (!sellPartyRoleQualifiers.parse(data, cursor)) {
            return false;
        }
        cursor += SellPartyRoleQualifiersField.BYTE_LENGTH;
        if (!mtfCommonSymbol.parse(data, cursor)) {
            return false;
        }
        cursor += MtfCommonSymbolField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!orderType.parse(data, cursor)) {
            return false;
        }
        cursor += OrderTypeField.BYTE_LENGTH;
        return tif.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = crossId.encode(data, cursor);
        cursor = crossType.encode(data, cursor);
        cursor = buySideClOrdId.encode(data, cursor);
        cursor = buySideOrderCapacity.encode(data, cursor);
        cursor = buySideClearingAccount.encode(data, cursor);
        cursor = buySideOrderQuantity.encode(data, cursor);
        if (buffer != null && buffer.length >= 51) {
            System.arraycopy(buffer, 47, data, cursor, 4); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 4, (byte) 0); // padding
        }
        cursor += 4;
        cursor = buySideFirmId.encode(data, cursor);
        cursor = buySidePartyRole.encode(data, cursor);
        cursor = buyMiFidFlags.encode(data, cursor);
        cursor = buyClientId.encode(data, cursor);
        cursor = buyInvestmentDecisionMaker.encode(data, cursor);
        cursor = buyExecutingTrader.encode(data, cursor);
        cursor = buyPartyRoleQualifiers.encode(data, cursor);
        cursor = sellSideClOrdId.encode(data, cursor);
        cursor = sellSideOrderCapacity.encode(data, cursor);
        cursor = sellSideClearingAccount.encode(data, cursor);
        cursor = sellSideOrderQuantity.encode(data, cursor);
        if (buffer != null && buffer.length >= 107) {
            System.arraycopy(buffer, 103, data, cursor, 4); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 4, (byte) 0); // padding
        }
        cursor += 4;
        cursor = sellSideFirmId.encode(data, cursor);
        cursor = sellSidePartyRole.encode(data, cursor);
        cursor = sellMiFidFlags.encode(data, cursor);
        cursor = sellClientId.encode(data, cursor);
        cursor = sellInvestmentDecisionMaker.encode(data, cursor);
        cursor = sellExecutingTrader.encode(data, cursor);
        cursor = sellPartyRoleQualifiers.encode(data, cursor);
        cursor = mtfCommonSymbol.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = orderType.encode(data, cursor);
        cursor = tif.encode(data, cursor);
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
            case "CrossId" -> Optional.of(crossId);
            case "CrossType" -> Optional.of(crossType);
            case "BuySideClOrdId" -> Optional.of(buySideClOrdId);
            case "BuySideOrderCapacity" -> Optional.of(buySideOrderCapacity);
            case "BuySideClearingAccount" -> Optional.of(buySideClearingAccount);
            case "BuySideOrderQuantity" -> Optional.of(buySideOrderQuantity);
            case "BuySideFirmId" -> Optional.of(buySideFirmId);
            case "BuySidePartyRole" -> Optional.of(buySidePartyRole);
            case "BuyMiFidFlags" -> Optional.of(buyMiFidFlags);
            case "BuyClientId" -> Optional.of(buyClientId);
            case "BuyInvestmentDecisionMaker" -> Optional.of(buyInvestmentDecisionMaker);
            case "BuyExecutingTrader" -> Optional.of(buyExecutingTrader);
            case "BuyPartyRoleQualifiers" -> Optional.of(buyPartyRoleQualifiers);
            case "SellSideClOrdId" -> Optional.of(sellSideClOrdId);
            case "SellSideOrderCapacity" -> Optional.of(sellSideOrderCapacity);
            case "SellSideClearingAccount" -> Optional.of(sellSideClearingAccount);
            case "SellSideOrderQuantity" -> Optional.of(sellSideOrderQuantity);
            case "SellSideFirmId" -> Optional.of(sellSideFirmId);
            case "SellSidePartyRole" -> Optional.of(sellSidePartyRole);
            case "SellMiFidFlags" -> Optional.of(sellMiFidFlags);
            case "SellClientId" -> Optional.of(sellClientId);
            case "SellInvestmentDecisionMaker" -> Optional.of(sellInvestmentDecisionMaker);
            case "SellExecutingTrader" -> Optional.of(sellExecutingTrader);
            case "SellPartyRoleQualifiers" -> Optional.of(sellPartyRoleQualifiers);
            case "MtfCommonSymbol" -> Optional.of(mtfCommonSymbol);
            case "Price" -> Optional.of(price);
            case "OrderType" -> Optional.of(orderType);
            case "Tif" -> Optional.of(tif);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof NewCrossBtfMessage message)) {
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
        if (!(other instanceof NewCrossBtfMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
